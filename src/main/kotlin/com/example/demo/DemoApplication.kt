package com.example.demo

import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.validation.BindingResult
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.ResponseBody

@SpringBootApplication
class DemoApplication

fun main(args: Array<String>) {
	runApplication<DemoApplication>(*args)
}

// uses constructor binding
class FormBeanConstructor(val input: Double? = null)

// uses property binding
class FormBeanProperty {
	val input: Double? = null
}

@Controller
class DemoController {

	@PostMapping("/constructor")
	@ResponseBody
	fun constructor(@Valid @ModelAttribute("formBean") formBean: FormBeanConstructor, result: BindingResult, model: Model): Double? {
		if (result.hasErrors()) {
			check(formBean == model.getAttribute("formBean")) // fails
			check(formBean == result.target) // fails
		}
		return formBean.input
	}

	@PostMapping("/property")
	@ResponseBody
	fun property(@Valid @ModelAttribute("formBean") formBean: FormBeanProperty, result: BindingResult, model: Model): Double? {
		if (result.hasErrors()) {
			check(formBean == model.getAttribute("formBean")) // succeeds
			check(formBean == result.target) // succeeds
		}
		return formBean.input
	}
}