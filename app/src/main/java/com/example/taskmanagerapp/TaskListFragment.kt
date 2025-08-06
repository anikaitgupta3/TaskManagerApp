package com.example.taskmanagerapp

import android.app.Application
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.text.TextUtils
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.view.SupportMenuInflater
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.core.view.isVisible
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskmanagerapp.databinding.DialogAddTaskBinding
import com.example.taskmanagerapp.databinding.FragmentTaskListBinding



// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
//lateinit var appDatabase: AppDatabase

/**
 * A simple [Fragment] subclass.
 * Use the [TaskListFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class TaskListFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding: FragmentTaskListBinding
    //private lateinit var binding1: DialogAddTaskBinding
    private lateinit var viewModel: TaskViewModel
    //private lateinit var adapter: TaskAdapter
    private lateinit var adapter: ListTaskAdapter
    private lateinit var menuHost: MenuHost

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        //return inflater.inflate(R.layout.fragment_task_list, container, false)
        //binding = FragmentTaskListBinding.inflate(inflater, container, false)
        binding= DataBindingUtil.inflate(inflater,R.layout.fragment_task_list,container,false)
        val dao = TaskDatabase.getInstance(requireContext().applicationContext).taskDAO
        val repository = TaskRepository(dao)
        val factory = TaskViewModelFactory(repository)
        viewModel = ViewModelProvider(this,factory)[TaskViewModel::class.java]
        //viewModel= ViewModelProvider(this, factory = TaskViewModelFactory()).get(TaskViewModel::class.java)
        //binding1= DataBindingUtil.inflate(inflater,R.layout.dialog_add_task,container,false)


        /*binding.viewmodel=viewModel
        binding.lifecycleOwner=this*/
        //adapter=TaskAdapter(viewModel.listoftask1.value!!,{selectedItem:Task->listItemClicked(selectedItem)})
        //adapter=ListTaskAdapter({selectedItem:Task->listItemClicked(selectedItem)})
        adapter=ListTaskAdapter(viewModel.listoftask1.value,{selectedItem:Task->listItemClicked(selectedItem)})
        binding.recyclerView.layoutManager= LinearLayoutManager(this.context)
        binding.recyclerView.adapter=adapter

        viewModel.taskvalue1.observe(viewLifecycleOwner,Observer{
            binding.pbar.isVisible=!it
        })

        viewModel.listoftask1.observe(viewLifecycleOwner, Observer {
            //adapter.taskList=it
            //adapter.notifyDataSetChanged()
            adapter.setTaskList(it)


        })
        binding.buttoncancel.setOnClickListener {
            viewModel.stopsync()

        }





        /*binding.root.apply {
            if (parent != null) {
                (parent as ViewGroup).removeView(this)
            }
        }*/
        binding.floatingActionButton.setOnClickListener{
            //it.findNavController().navigate(R.id.action_taskListFragment_to_addTaskFragment)
            //val contentView = LayoutInflater.from(this.getContext()).inflate(R.layout.dialog_add_task, null, false)
            var binding1:DialogAddTaskBinding= DataBindingUtil.inflate(inflater,R.layout.dialog_add_task,container,false)
            AlertDialog.Builder(this.requireContext())
                .setTitle("Add Task")
                //.setView(contentView)
                .setView(binding1.root)
                .setPositiveButton("Add") { _, _ ->
                    /*val title = contentView.findViewById<EditText>(R.id.title).text.toString()

                    val description=contentView.findViewById<EditText>(R.id.description).text.toString()
                    val isCompleted = contentView.findViewById<CheckBox>(R.id.isCompleted).isChecked*/
                    val title=binding1.title.text.toString()
                    val description=binding1.description.text.toString()
                    val isCompleted=binding1.isCompleted.isChecked

                    if(!TextUtils.isEmpty(title) && !TextUtils.isEmpty(description)){
                        viewModel.inserttask(Task(title,description,isCompleted))
                    }
                    else{
                        Toast.makeText(this.context,"Please enter title and description",Toast.LENGTH_LONG).show()
                    }
                    }
                    .setNegativeButton("Cancel") { _, _ ->
                    }
                .show()


        }
        binding.buttonnotif.setOnClickListener {
            checkPermission()
        }
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.inserttask(Task("Task 1", "Description 1", true))
        Thread.sleep(10)
        viewModel.inserttask(Task("Task 2", "Description 2", false))
        Thread.sleep(10)
        viewModel.inserttask(Task("Task 3", "Description 3", false))
        Thread.sleep(10)
        menuHost=requireActivity()
        menuHost.addMenuProvider(object: MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                when (menuItem.itemId) {
                    R.id.settings -> {
                        findNavController().navigate(R.id.action_taskListFragment_to_settingFragment)
                    }
                }
                return true
            }
        },viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        /*sharedPreferences=requireActivity().getPreferences(Context.MODE_PRIVATE)
        val editor=sharedPreferences.edit()*/

    }
    override fun onDestroyView() {
        super.onDestroyView()
        //binding.recyclerView.adapter = null

        viewModel.deletetask()
    }
     /*fun onCreateOptionsMenu(menu: Menu): Boolean {
        //val inflater: MenuInflater
         val inflater: MenuInflater

         inflater.inflate(R.menu.menu, menu)
         return true
    }
     override fun onOptionsItemSelected(item: MenuItem): Boolean {

        // Handle item selection.
         findNavController().navigate(R.id.action_taskListFragment_to_settingFragment)
        return true


    }*/



    //You c
    private fun listItemClicked(task: Task){
        //viewModel.inserttask(task)
        Toast.makeText(this.context,"selected name is ${task.title} and description is ${task.description}",Toast.LENGTH_LONG).show()
    }
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    fun checkPermission(){
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                android.Manifest.permission.POST_NOTIFICATIONS
            ) ==
                    PackageManager.PERMISSION_GRANTED -> {
                // Camera permission is already granted. Feel free to take photos!
                dothisnow()
            }

            ActivityCompat.shouldShowRequestPermissionRationale(
                requireActivity(),
                android.Manifest.permission.POST_NOTIFICATIONS
            ) -> {
                // The permission was denied some time before. Show the rationale!
                AlertDialog.Builder(requireContext())
                    .setTitle("Permission required")
                    .setMessage("This app needs permission to access this feature.")
                    .setPositiveButton("Grant") { _, _ ->
                        notRequestPermissionLauncher
                            .launch(android.Manifest.permission.POST_NOTIFICATIONS)
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }

            else -> {
                // The permission is not granted. Ask for it
                notRequestPermissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
            }
        }

    }
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private val notRequestPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission(),
            ::onRequestnotPermissionResult
        )
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun onRequestnotPermissionResult(granted: Boolean) {
        if (granted) {
            // Fine. Feel free to take photos!
            dothisnow()

        } else if (!ActivityCompat
                .shouldShowRequestPermissionRationale(requireActivity(), android.Manifest.permission.POST_NOTIFICATIONS)) {
            // "Don't ask again"
            AlertDialog.Builder(requireActivity())
                .setTitle("Permission required")
                .setMessage("This app needs permission to access this feature. " +
                        "Please grant it in Settings.")
                .setPositiveButton("Grant") { _, _ ->
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts("package",context?.packageName, null),
                    )
                    try {
                        startActivity(intent)
                    } catch (e: ActivityNotFoundException) {
                        Toast.makeText(requireContext(), "Cannot open settings", Toast.LENGTH_LONG)
                            .show()
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        } else {
            // The permission was denied without checking "Don't ask again".
            // Do nothing, wait for better times…
        }
    }
    fun dothisnow(){
        val intent = Intent(requireContext().applicationContext, MainActivity::class.java)
        val pIntent = PendingIntent.getActivity(requireContext().applicationContext, 0, intent, PendingIntent.FLAG_IMMUTABLE)
        val notificationBuilder = NotificationCompat.Builder(requireContext().applicationContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Requested Notification")
            .setContentText("Food is ready!This is a requested notification")
            .setStyle(NotificationCompat.BigTextStyle())
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pIntent)

        val notificationManager = requireContext().getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(1,notificationBuilder.build())
    }



    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment TaskListFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            TaskListFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}