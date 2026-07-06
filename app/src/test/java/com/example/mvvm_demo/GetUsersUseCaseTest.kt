package com.example.mvvm_demo
/*
class GetUsersUseCaseTest {

    private val repository =
        mockk<UserRepository>()

    private lateinit var useCase:
            GetUsersUseCase

    @Before
    fun setup() {

        useCase = GetUsersUseCase(
            repository
        )
    }

    @Test
    fun returnsUsers() = runTest {

        val fakeUsers = listOf(
            User(1, "Dhruvi"),
            User(2, "Rahul")
        )

        coEvery {
            repository.getUsers()
        } returns fakeUsers

        val result = useCase()

        assertEquals(
            fakeUsers,
            result
        )

        coVerify {
            repository.getUsers()
        }
    }
}*/
