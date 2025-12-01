package com.example.controltareasdocente.presentation.navigation

sealed class NavRoutes(val route: String) {
    object Login : NavRoutes("auth/login")
    object TeacherHome : NavRoutes("teacher/home")
    object TeacherTaskList : NavRoutes("teacher/taskList/{groupId}/{subjectId}") {
        fun createRoute(groupId: String, subjectId: String) = "teacher/taskList/$groupId/$subjectId"
    }
    object TeacherTaskDetail : NavRoutes("teacher/taskDetail/{taskId}") {
        fun createRoute(taskId: String) = "teacher/taskDetail/$taskId"
    }
    object TeacherCreateTask : NavRoutes("teacher/createTask/{groupId}/{subjectId}") {
        fun createRoute(groupId: String, subjectId: String) = "teacher/createTask/$groupId/$subjectId"
    }
    object ParentHome : NavRoutes("parent/home")
    object ParentTaskList : NavRoutes("parent/taskList/{studentId}") {
        fun createRoute(studentId: String) = "parent/taskList/$studentId"
    }
    object ParentTaskDetail : NavRoutes("parent/taskDetail/{taskId}/{studentId}") {
        fun createRoute(taskId: String, studentId: String) = "parent/taskDetail/$taskId/$studentId"
    }
}
