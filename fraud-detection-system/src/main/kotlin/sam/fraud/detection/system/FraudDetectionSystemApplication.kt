package sam.fraud.detection.system

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class FraudDetectionSystemApplication

fun main(args: Array<String>) {
	runApplication<FraudDetectionSystemApplication>(*args)
}

