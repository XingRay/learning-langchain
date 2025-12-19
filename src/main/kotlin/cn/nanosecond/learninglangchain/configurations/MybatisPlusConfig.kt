package cn.nanosecond.learninglangchain.configurations

import cn.nanosecond.learninglangchain.util.TimeUtil
import com.baomidou.mybatisplus.annotation.DbType
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor
import org.apache.ibatis.reflection.MetaObject
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@Configuration
class MybatisPlusConfig {

    /**
     * 配置 MyBatis-Plus 拦截器，包含分页插件
     */
    @Bean
    fun mybatisPlusInterceptor(): MybatisPlusInterceptor {
        val interceptor = MybatisPlusInterceptor()
        // 添加分页插件，指定数据库类型为 MYSQL
        interceptor.addInnerInterceptor(PaginationInnerInterceptor(DbType.MYSQL))
        return interceptor
    }

    /**
     * 自动填充配置
     */
    @Bean
    fun metaObjectHandler(): MetaObjectHandler = object : MetaObjectHandler {

        override fun insertFill(metaObject: MetaObject) {
            val currentTime = TimeUtil.nowMills()
            this.setFieldValByName("createdTime", currentTime, metaObject)
            this.setFieldValByName("updatedTime", currentTime, metaObject)
        }

        override fun updateFill(metaObject: MetaObject) {
            val currentTime = TimeUtil.nowMills()
            this.setFieldValByName("updatedTime", currentTime, metaObject)
        }
    }
}