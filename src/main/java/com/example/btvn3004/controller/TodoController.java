package com.example.btvn3004.controller;


import com.example.btvn3004.entity.Todo;
import com.example.btvn3004.repository.TodoRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller //đánh dấu controller xử lý request
@RequiredArgsConstructor
public class TodoController {
    //tiêm repo
    private final TodoRepository todoRepository;

    //1 :Trang nhập tên
  //  Tạo TodoController xử lý logic lấy toàn bộ task từ database và đẩy ra View qua Model.
//    Sử dụng Thymeleaf th:each để render danh sách task ra bảng.
    //tầng truy cập
    @GetMapping("/")
    public String home(){
        return "welcome";
    }

    // xử lý Form POST từ Welcome
    @PostMapping("/save-name")
    public String saveName(
            //lấy dữ liệu từ input name ="name"
            @RequestParam String name,

            // session để lưu dữ liệu
            HttpSession session
    ){
        //neu người dùng ko nhập gì thì quay lại trang dang nhap
        if(name == null || name.trim().isEmpty()){
            return "welcome";
        }

        //lưu vào session vs key =ownerNamw, value là tên ng dùng
        session.setAttribute("ownerName",name);
        return "redirect:/todos";


    }
  //hiển thị danh sách
    @GetMapping("/todos")
    public String list(Model model, HttpSession session){
        //lấy tên user từ sesion
        String owner =(String) session.getAttribute("ownerName");
        if(owner == null){
            return "redirect:/";
        }
        model.addAttribute("todos",todoRepository.findAll());

        model.addAttribute("owner",owner);

        model.addAttribute("todo",new Todo());
        return "list";
    }

    //3:Thêm mới
    @PostMapping("/todos")
    public String add (
            @Valid @ModelAttribute("todo") Todo todo, BindingResult result,
            Model model,
            HttpSession session
    ){
        //nếu có lỗi validate
        if(result.hasErrors()){
            //load lại danh sách
            model.addAttribute("todos",todoRepository.findAll());
            //giữ lại owner
            model.addAttribute("owner",session.getAttribute("ownerName"));
            //trả lại form ( hiển thị lỗi)
            return "list";
        }
        todoRepository.save(todo);
        //redirect để tránh submit tại form
        return "redirect:/todos";
    }

    //4:edit( update)
    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,Model model,HttpSession session ){
        //check session
        if(session.getAttribute("ownerName") == null){
            return "redirect:/";
        }
//         tìm todo theo id roi đổ dữ liệu vào form
        Todo todo = todoRepository.findById(id).orElseThrow();
        model.addAttribute("todo",todo);
        model.addAttribute("todos",todoRepository.findAll());
        model.addAttribute("owner",session.getAttribute("ownerName"));
        return "list";
    }
    //5:delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        todoRepository.deleteById(id);
        // quay lại danh sách
        return "redirect:/todos";

    }


}
