package cn.nanosecond.learninglangchain

import cn.nanosecond.learninglangchain.appointment.Appointment
import cn.nanosecond.learninglangchain.appointment.AppointmentService
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class AppointmentServiceTest(
    @Autowired
    private val appointmentService: AppointmentService
) {

    @Test
    fun testGetOne(){
        val appointment = Appointment(
            id = null,
            username = "张三",
            idCard = "123456789012345678",
            department = "内科",
            date = "2025-04-14",
            time = "09:30",
            doctorName = ""
        )

        val appointmentFromDb = appointmentService.getOne(appointment)
        println(appointmentFromDb)
    }

    @Test
    fun testSave(){
        val appointment = Appointment(
            id = null,
            username = "张三",
            idCard = "123456789012345678",
            department = "内科",
            date = "2025-04-14",
            time = "09:30",
            doctorName = "张医生"
        )
        val saved = appointmentService.save(appointment)
        println(saved)
    }

    @Test
    fun testRemoveById(){
        val removed = appointmentService.removeById(1L)
        println(removed)
    }
}