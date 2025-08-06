package com.example.taskmanagerapp

import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.time.delay
import kotlinx.coroutines.withContext
import java.sql.Types.NULL

//var sharedPref = getSharedPreferences("myPref", Context.MODE_PRIVATE)
//val editor = sharedPref.edit()
//lateinit var sharedPreferences: SharedPreferences
class TaskViewModel(private val repository: TaskRepository): ViewModel() {

    //val tasks=repository.tasks



    private var listoftask= MutableLiveData<List<Task>>()
    private var switchvalue= MutableLiveData<Boolean>()
    //lateinit var job: Job
    private lateinit var myJob :Job
    lateinit private var myScope : CoroutineScope

    val switchvalue1: LiveData<Boolean>
        get()=switchvalue
    init {
        switchvalue.value= false
    }
    private var taskvalue= MutableLiveData<Boolean>()

    val taskvalue1: LiveData<Boolean>
        get()=taskvalue
    init {
        taskvalue.value= true
    }
    val listoftask1:LiveData<List<Task>>
        get()=listoftask
    init {

        listoftask.value= emptyList<Task>()

    }

     fun inserttask(task: Task) {

         viewModelScope.launch {
             //myJob=Job()
             taskvalue.value = false


             withContext(IO) {
                 repository.insert(task)
             }
             //myJob.join()
             //delay(200)


             listoftask.value = repository.tasks.value
             taskvalue.value = true
         }

     }

    fun stopsync(){
       // myJob.cancel()
        viewModelScope.cancel()
        taskvalue.value=true

    }
    fun deletetask(){
        val list=listoftask.value?.toMutableList()
        list?.clear()
        listoftask.value=list!!

    }
    /*fun updatetono(){
        switchvalue.value=false
    }
    fun updatetoyes(){
        switchvalue.value=true
    }*/
    /*fun cancelsync(){

    }*/

    fun saveData(data: Boolean) {
        switchvalue.value=data
        viewModelScope.launch {
            SharedPreferencesManager.saveValue("data_key", data)
        }
    }

    fun loadData(): Boolean {
        val valueofbool= SharedPreferencesManager.getValue("data_key", false)
        switchvalue.value=valueofbool
        return valueofbool
    }


}