package com.example.controltareasdocente.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navArgument
import androidx.navigation.compose.rememberNavController
import com.example.controltareasdocente.domain.model.User
import com.example.controltareasdocente.domain.model.UserRole
import com.example.controltareasdocente.presentation.auth.AuthViewModel
import com.example.controltareasdocente.presentation.auth.LoginScreen
import com.example.controltareasdocente.presentation.parent.ParentHomeScreen
import com.example.controltareasdocente.presentation.parent.ParentTaskDetailScreen
import com.example.controltareasdocente.presentation.parent.ParentTaskListScreen
import com.example.controltareasdocente.presentation.parent.ParentViewModel
import com.example.controltareasdocente.presentation.teacher.TeacherCreateTaskScreen
import com.example.controltareasdocente.presentation.teacher.TeacherHomeScreen
import com.example.controltareasdocente.presentation.teacher.TeacherTaskDetailScreen
import com.example.controltareasdocente.presentation.teacher.TeacherTaskListScreen
import com.example.controltareasdocente.presentation.teacher.TeacherViewModel

@Composable
fun AppNavHost(
    appNavigator: AppNavigator,
    authViewModel: AuthViewModel,
    currentUser: User?,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    appNavigator.navController = navController

    val startDestination = when (currentUser?.role) {
        UserRole.DOCENTE -> NavRoutes.TeacherHome.route
        UserRole.PADRE -> NavRoutes.ParentHome.route
        else -> NavRoutes.Login.route
    }

    NavHost(navController = navController, startDestination = startDestination, modifier = modifier) {
        composable(NavRoutes.Login.route) {
            LoginScreen(
                onLogin = { email, password -> authViewModel.login(email, password) },
                onRegister = { name, email, password, role -> authViewModel.register(name, email, password, role) }
            )
        }
        composable(NavRoutes.TeacherHome.route) {
            val teacherViewModel: TeacherViewModel = hiltViewModel()
            val teacherId = currentUser?.id ?: ""
            TeacherHomeScreen(
                teacherId = teacherId,
                viewModel = teacherViewModel,
                onOpenTaskList = { group, subject ->
                    navController.navigate(NavRoutes.TeacherTaskList.createRoute(group.id, subject.id))
                },
                onCreateTask = { group, subject ->
                    navController.navigate(NavRoutes.TeacherCreateTask.createRoute(group.id, subject.id))
                }
            )
        }
        composable(
            NavRoutes.TeacherTaskList.route,
            arguments = listOf(
                navArgument("groupId") { type = NavType.StringType },
                navArgument("subjectId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val teacherViewModel: TeacherViewModel = hiltViewModel()
            val teacherId = currentUser?.id ?: ""
            TeacherTaskListScreen(
                teacherId = teacherId,
                groupId = backStackEntry.arguments?.getString("groupId"),
                subjectId = backStackEntry.arguments?.getString("subjectId"),
                viewModel = teacherViewModel,
                onTaskSelected = { task ->
                    navController.navigate(NavRoutes.TeacherTaskDetail.createRoute(task.id))
                }
            )
        }
        composable(
            NavRoutes.TeacherCreateTask.route,
            arguments = listOf(
                navArgument("groupId") { type = NavType.StringType },
                navArgument("subjectId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getString("groupId") ?: ""
            val subjectId = backStackEntry.arguments?.getString("subjectId") ?: ""
            val teacherId = currentUser?.id ?: ""
            val teacherViewModel: TeacherViewModel = hiltViewModel()
            TeacherCreateTaskScreen(
                groupId = groupId,
                subjectId = subjectId,
                teacherId = teacherId,
                onSave = { task ->
                    teacherViewModel.createTask(task, groupId, emptyList())
                    navController.popBackStack()
                }
            )
        }
        composable(
            NavRoutes.TeacherTaskDetail.route,
            arguments = listOf(navArgument("taskId") { type = NavType.StringType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
            val teacherViewModel: TeacherViewModel = hiltViewModel()
            TeacherTaskDetailScreen(taskId = taskId, viewModel = teacherViewModel)
        }
        composable(NavRoutes.ParentHome.route) {
            val parentViewModel: ParentViewModel = hiltViewModel()
            val parentId = currentUser?.id ?: ""
            ParentHomeScreen(
                parentId = parentId,
                viewModel = parentViewModel,
                onStudentSelected = { },
                onTaskSelected = { task, student ->
                    navController.navigate(NavRoutes.ParentTaskDetail.createRoute(task.id, student.id))
                }
            )
        }
        composable(
            NavRoutes.ParentTaskList.route,
            arguments = listOf(navArgument("studentId") { type = NavType.StringType })
        ) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            val parentViewModel: ParentViewModel = hiltViewModel()
            val tasksState = parentViewModel.getTasksForSelectedStudent().collectAsState().value
            ParentTaskListScreen(tasks = tasksState) { task ->
                navController.navigate(NavRoutes.ParentTaskDetail.createRoute(task.id, studentId))
            }
        }
        composable(
            NavRoutes.ParentTaskDetail.route,
            arguments = listOf(
                navArgument("taskId") { type = NavType.StringType },
                navArgument("studentId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
            val parentViewModel: ParentViewModel = hiltViewModel()
            val task = parentViewModel.getTasksForSelectedStudent().value.firstOrNull { it.id == taskId }
            task?.let { ParentTaskDetailScreen(task = it) }
        }
    }
}
