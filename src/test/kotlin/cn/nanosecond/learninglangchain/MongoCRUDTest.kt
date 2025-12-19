package cn.nanosecond.learninglangchain

import cn.nanosecond.learninglangchain.ai.bean.ChatMessages
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.data.mongodb.core.MongoTemplate
import org.springframework.data.mongodb.core.query.Criteria
import org.springframework.data.mongodb.core.query.Query
import org.springframework.data.mongodb.core.query.Update

@SpringBootTest
class MongoCRUDTest(
    @Autowired
    private val mongoTemplate: MongoTemplate
) {

//    @Test
//    fun testInsert() {
//        mongoTemplate.insert(ChatMessages(1L, "聊天记录"))
//    }

    @Test
    fun testInsert2() {
        mongoTemplate.insert(ChatMessages(null, "聊天记录2"))
    }

    @Test
    fun testFindById() {
        val result = mongoTemplate.findById("693e57c78a681b10f208934f", ChatMessages::class.java)
        println("result:${result}")
    }

    @Test
    fun updateTest(){
        val criteria = Criteria.where("_id").`is`("693e57c78a681b10f208934f")
        val query = Query(criteria)
        val update = Update()
        update.set("content", "新的聊天记录列表")
        mongoTemplate.upsert(query, update, ChatMessages::class.java)
    }

    @Test
    fun testDelete(){
        val criteria = Criteria.where("_id").`is`("693e57c78a681b10f208934f")
        val query = Query(criteria)
        mongoTemplate.remove(query, ChatMessages::class.java)
    }
}