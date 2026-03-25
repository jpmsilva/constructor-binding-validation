package com.example.demo

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.HttpStatus
import org.springframework.test.web.servlet.client.RestTestClient
import org.springframework.util.LinkedMultiValueMap


@WebMvcTest(DemoController::class)
@AutoConfigureRestTestClient
class DemoControllerTest(@Autowired private val restTestClient: RestTestClient) {

	@Test
	fun `Call form bean with property binding with valid parameters`() {
		restTestClient.post()
			.uri("/property")
			.body(LinkedMultiValueMap<String, Any>().apply { add("input", "0.1") })
			.exchange()
			.expectStatus()
			.isEqualTo(HttpStatus.OK)
	}

	@Test
	fun `Call form bean with property binding with invalid parameters`() {
		restTestClient.post()
			.uri("/property")
			.body(LinkedMultiValueMap<String, Any>().apply { add("input", "aaa") })
			.exchange()
			.expectStatus()
			.isEqualTo(HttpStatus.OK)
	}

	@Test
	fun `Call form bean with constructor binding with valid parameters`() {
		restTestClient.post()
			.uri("/constructor")
			.body(LinkedMultiValueMap<String, Any>().apply { add("input", "0.1") })
			.exchange()
			.expectStatus()
			.isEqualTo(HttpStatus.OK)
	}

	@Test
	fun `Call form bean with constructor binding with invalid parameters`() {
		restTestClient.post()
			.uri("/constructor")
			.body(LinkedMultiValueMap<String, Any>().apply { add("input", "aaa") })
			.exchange()
			.expectStatus()
			.isEqualTo(HttpStatus.OK)
	}
}