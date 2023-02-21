@file:Suppress("DEPRECATION")

package bstu.khartanovich.locationlogger

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.InstrumentationRegistry
import androidx.test.runner.AndroidJUnit4
import bstu.khartanovich.locationlogger.model.LocationLoggerDataBase
import bstu.khartanovich.locationlogger.model.UserStatus
import bstu.khartanovich.locationlogger.model.UserStatusDao
import kotlinx.coroutines.runBlocking
import org.junit.*
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
open class UserStatusDaoTest {

    @get:Rule
    var instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var db: LocationLoggerDataBase
    private lateinit var dao: UserStatusDao

    @Before
    fun init() {
        db = Room.inMemoryDatabaseBuilder(InstrumentationRegistry.getContext(), LocationLoggerDataBase::class.java)
            .build()
        dao = db.userStatusDao()
    }

    @After
    fun closeDb() {
        db.close()
        dao = db.userStatusDao()
    }

    @Test
    fun insertUserStatus() {
        val status = UserStatus(1, 2.0, 3.0, 1)
        runBlocking {
            dao.insert(status)
        }

        val inserted = LiveDataTestUtil.getValue(dao.getStatus(1))

        Assert.assertNotEquals(inserted, null)
    }
}
