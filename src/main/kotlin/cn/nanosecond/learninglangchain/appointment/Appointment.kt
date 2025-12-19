package cn.nanosecond.learninglangchain.appointment

import com.baomidou.mybatisplus.annotation.IdType
import com.baomidou.mybatisplus.annotation.TableField
import com.baomidou.mybatisplus.annotation.TableId
import com.baomidou.mybatisplus.annotation.TableName

@TableName("appointment")
data class Appointment(
    @TableId(type = IdType.AUTO)
    val id: Long? = null,

    val username: String,

    @TableField("id_card")
    val idCard: String,
    val department: String,
    val date: String,
    val time: String,

    @TableField("doctor_name")
    val doctorName: String,
)