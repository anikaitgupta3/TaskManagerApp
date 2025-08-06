package com.example.taskmanagerapp

class MyClass {
    fun saveData(data: Boolean) {
        SharedPreferencesManager.saveValue("data_key", data)
    }

    fun loadData(): Boolean {
        return SharedPreferencesManager.getValue("data_key", false)
    }

}