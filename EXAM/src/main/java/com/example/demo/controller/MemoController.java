package com.example.demo.controller;


import com.example.demo.domain.dto.MemoDto;
import com.example.demo.domain.service.MemoService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.beans.PropertyEditorSupport;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
@Slf4j
@RequestMapping("/memo")
public class MemoController {

    @Autowired
    private MemoService memoService;

	@GetMapping("/add")
	public void add_get()throws Exception {
		log.info("GET /memo/add...");
	}

	@PostMapping("/add")
	public String add_post(
            //01 파라미터 받기(MemoDto)
            @Valid MemoDto dto,                     //클라이언트 입력값을 Dto 에 바인딩 하고 유효성 검증(@Valid)
            BindingResult bindingResult,            //검증 결과(오류 여부)를 담는 객체
            Model model,                            //뷰로 전달할 데이터 저장용
            RedirectAttributes redirectAttributes   //리다이렉트 시 1회성 메시지를 전달
    ) throws Exception
    {
		log.info("POST /memo/add...");

        //02 유효성 검증(BindingResult)
        log.info("유효성 검증 확인 : "+bindingResult.hasErrors()); // bindingResult(검증 결과(오류 여부)를 담는 객체)에 hasErrors. 에러(오류)가 있는지 확인

        if (bindingResult.hasErrors()){ // 만약 오류가 있다면
            for(FieldError error : bindingResult.getFieldErrors()){ // 입력값 검증에서 문제가 생긴 각 필드를 하나씩 꺼내서 처리

                // log로 어떤 필드에서 오류가 발생했는지, 오류 메시지는 무엇인지 출력
                log.info("Error Field : "+ error.getField() + // 오류가 발생한 입력 필드 이름
                        " Error Message : " + error.getDefaultMessage()); // 오류 메시지 출력함
                model.addAttribute(error.getField(),error.getDefaultMessage()); // 뷰로 데이터를 전달하기 위해 model에 저장함
            }
            //- 유효성 검증 오류 발생시 -> memo/add 이동(오류필트메시지 전달)
            return "memo/add";
        }

        //03 서비스 실행(memoService(dto) 전달 후 memoId값 반환)
        Long memoId =  memoService.addMemoTx(dto);

        //04 뷰로 이동 Redirect:/ , 리다이렉트 메시지 전달
        if (memoId != null) // 저장이 되었다면 메시지 추가
            redirectAttributes.addFlashAttribute("result","메모저장 성공 ID : " + memoId);

        return memoId !=null ? "redirect:/" : "memo/add";   // 저장 성공 시 "/"로 리다이렉트함.  실패 시 "memo/add" 로 다시 이동.
	}

}


