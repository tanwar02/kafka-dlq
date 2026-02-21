package rapipay.nye.kafka.service

import org.apache.kafka.common.protocol.types.ArrayOf
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.DltHandler
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.annotation.RetryableTopic
import org.springframework.kafka.support.KafkaHeaders
import org.springframework.messaging.handler.annotation.Header
import org.springframework.retry.annotation.Backoff
import org.springframework.stereotype.Service
import rapipay.nye.kafka.payload.User

@Service
class KafkaJsonConsumer {

    var logger: Logger = LoggerFactory.getLogger(this::class.java)

    @KafkaListener(topics = ["jsonTopic"], groupId = "group")
    @RetryableTopic(attempts = "3", backoff = Backoff(delay = 4000))
    fun consumeJsonData(user: User, @Header(KafkaHeaders.RECEIVED_TOPIC) topic: String){

        logger.info("json message recieved from topic $topic : $user")
        user.mobile.toLong()
    }

    @DltHandler
    fun deadMessage(user: User){

        logger.error("dead message : $user")
    }
}