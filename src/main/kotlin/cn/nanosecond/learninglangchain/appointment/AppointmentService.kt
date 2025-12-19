package cn.nanosecond.learninglangchain.appointment

import com.baomidou.mybatisplus.extension.kotlin.KtQueryWrapper
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl
import org.springframework.stereotype.Service

@Service
class AppointmentService : ServiceImpl<AppointmentMapper, Appointment>() {

    fun getOne(appointment: Appointment): Appointment? {
        val query = KtQueryWrapper(Appointment::class.java)
            .eq(Appointment::username, appointment.username)
            .eq(Appointment::idCard, appointment.idCard)
            .eq(Appointment::department, appointment.department)
            .eq(Appointment::date, appointment.date)
            .eq(Appointment::time, appointment.time)

        return baseMapper.selectOne(query)
    }
}