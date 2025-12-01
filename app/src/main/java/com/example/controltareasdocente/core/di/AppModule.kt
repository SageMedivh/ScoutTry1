package com.example.controltareasdocente.core.di

import com.example.controltareasdocente.data.repository.AcademicRepositoryImpl
import com.example.controltareasdocente.data.repository.AuthRepositoryImpl
import com.example.controltareasdocente.data.repository.NotificationRepositoryImpl
import com.example.controltareasdocente.data.repository.TaskRepositoryImpl
import com.example.controltareasdocente.domain.repository.AcademicRepository
import com.example.controltareasdocente.domain.repository.AuthRepository
import com.example.controltareasdocente.domain.repository.NotificationRepository
import com.example.controltareasdocente.domain.repository.TaskRepository
import com.example.controltareasdocente.domain.usecase.CreateTaskUseCase
import com.example.controltareasdocente.domain.usecase.GetNotificationsForUserUseCase
import com.example.controltareasdocente.domain.usecase.GetParentStudentsUseCase
import com.example.controltareasdocente.domain.usecase.GetTasksForStudentUseCase
import com.example.controltareasdocente.domain.usecase.GetTeacherGroupsUseCase
import com.example.controltareasdocente.domain.usecase.GetTeacherSubjectsUseCase
import com.example.controltareasdocente.domain.usecase.UpdateTaskStatusUseCase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideAuthRepository(auth: FirebaseAuth, firestore: FirebaseFirestore): AuthRepository =
        AuthRepositoryImpl(auth, firestore)

    @Provides
    @Singleton
    fun provideAcademicRepository(firestore: FirebaseFirestore): AcademicRepository =
        AcademicRepositoryImpl(firestore)

    @Provides
    @Singleton
    fun provideTaskRepository(firestore: FirebaseFirestore): TaskRepository =
        TaskRepositoryImpl(firestore)

    @Provides
    @Singleton
    fun provideNotificationRepository(firestore: FirebaseFirestore): NotificationRepository =
        NotificationRepositoryImpl(firestore)

    @Provides
    @Singleton
    fun provideCreateTaskUseCase(taskRepository: TaskRepository, notificationRepository: NotificationRepository): CreateTaskUseCase =
        CreateTaskUseCase(taskRepository, notificationRepository)

    @Provides
    @Singleton
    fun provideGetTeacherGroupsUseCase(academicRepository: AcademicRepository): GetTeacherGroupsUseCase =
        GetTeacherGroupsUseCase(academicRepository)

    @Provides
    @Singleton
    fun provideGetTeacherSubjectsUseCase(academicRepository: AcademicRepository): GetTeacherSubjectsUseCase =
        GetTeacherSubjectsUseCase(academicRepository)

    @Provides
    @Singleton
    fun provideGetParentStudentsUseCase(academicRepository: AcademicRepository): GetParentStudentsUseCase =
        GetParentStudentsUseCase(academicRepository)

    @Provides
    @Singleton
    fun provideGetTasksForStudentUseCase(taskRepository: TaskRepository): GetTasksForStudentUseCase =
        GetTasksForStudentUseCase(taskRepository)

    @Provides
    @Singleton
    fun provideUpdateTaskStatusUseCase(taskRepository: TaskRepository): UpdateTaskStatusUseCase =
        UpdateTaskStatusUseCase(taskRepository)

    @Provides
    @Singleton
    fun provideGetNotificationsForUserUseCase(notificationRepository: NotificationRepository): GetNotificationsForUserUseCase =
        GetNotificationsForUserUseCase(notificationRepository)
}
