package ss07.javaweb.it210_ss07_02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import ss07.javaweb.it210_ss07_02.model.Dish;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/marchant/dish")
public class DishController {
    @ModelAttribute("catigories")
    public List<String> getCategories(){
        return Arrays.asList("Món chính","Đồ uống","Tráng miệng","Topping");
    }

    @GetMapping("/add")
    public String showAddForm(Model model){
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @GetMapping("/edit")
    public String showEditForm(Model model){
        model.addAttribute("dish", new Dish("Trà sữa","Đồ uống"));
        return "dish-edit";
    }
    @GetMapping("/search")
    public String showShearchPage(){
        return "dish-search";
    }

    /*
    Vi phạm nguyên tắc DRY (Don't Repeat Yourself - Đừng lặp lại chính mình)
    "model.addAttribute("categories",categories);" 3 lần
    Nếu mở rộng 20 trang giao diện, nếu code sai phải sửa 20 chỗ
    => dễ: sửa thiếu, data không đồng bộ giữa các trang, khó bảo trì

     */


}
