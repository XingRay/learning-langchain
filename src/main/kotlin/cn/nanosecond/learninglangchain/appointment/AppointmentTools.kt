package cn.nanosecond.learninglangchain.appointment

import dev.langchain4j.agent.tool.P
import dev.langchain4j.agent.tool.Tool
import org.springframework.stereotype.Component

@Component
class AppointmentTools(
    private val appointmentService: AppointmentService
) {

    @Tool(
//        name = "预约挂号",
        name = "bookAppointment",
        value = ["根据参数， 先执行工具方法queryDepartment查询是否可预约， 并直接给用户回答是否可预约， 并让用户确认所有预约信息， 用户确认后再进行预约。 "]
    )
    fun bookAppointment(appointment: Appointment): String {
        val appointmentInDb = appointmentService.getOne(appointment)
        if (appointmentInDb != null) {
            return "您在相同的科室和时间已有预约"
        }

        val saveAppointment = appointment.copy(
            id = null
        )
        val saved = appointmentService.save(saveAppointment)
        if (saved) {
            return "预约成功并返回预约详情"
        } else {
            return "预约失败"
        }
    }


    @Tool(
//        name = "取消预约挂号",
        name = "cancelAppointment",
        value = ["根据参数， 查询预约是否存在， 如果存在则删除预约记录并返回取消预约成功， 否则返回取消预约失败"]
    )
    fun cancelAppointment(appointment: Appointment): String {
        val appointmentInDb = appointmentService.getOne(appointment)
        if (appointmentInDb == null) {
            return "您没有预约记录，请核对预约的科室和时间"
        }
        val removed = appointmentService.removeById(appointment.id)
        if (removed) {
            return "取消预约成功"
        } else {
            return "取消预约失败"
        }
    }

    @Tool(
//        name = "查询是否有号源",
        name = "queryAppointmentSlotIsAvailable",
        value = ["根据科室名称， 日期， 时间和医生查询是否有号源， 并返回给用户"]
    )
    fun queryDepartment(
        @P(value = "科室名称")
        name: String,
        @P("日期")
        data: String,
        @P("时间，可选值：上午、下午")
        time: String,
        @P("医生名称", required = false)
        doctorName: String?,
    ): Boolean {
        println("查询是否有号源")
        println("科室名称：$name")
        println("日期：$data")
        println("时间：$time")
        println("医生名称：$doctorName")

        // TODO: 维护医生的排班信息
        // 如果没有指定医生名字，则根据其他条件查询是否有可以预约的医生（有返回 true， 否则返回 false）

        // 如果指定了医生名字， 则判断医生是否有排班（没有排班返回false）
        // 如果有排班，则判断医生排班时间段是否已约满（约满则返回false，否则返回true）

        return true
    }
}