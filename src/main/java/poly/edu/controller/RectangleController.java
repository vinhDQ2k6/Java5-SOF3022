package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/rectangle")
public class RectangleController {

    @GetMapping("/form")
    public String form() {
        return "rectangleCalc"; // templates/rectangleCalc.html
    }

    @PostMapping("/calc")
    public String calculate(
            @RequestParam(required = false) Double width,
            @RequestParam(required = false) Double height,
            Model model) {
        model.addAttribute("width", width);
        model.addAttribute("height", height);

        if (width == null || height == null) {
            model.addAttribute("message", "Please enter both width and height.");
            model.addAttribute("success", false);
            return "rectangleCalc";
        }
        if (width < 0 || height < 0) {
            model.addAttribute("message", "Width and height must be non-negative.");
            model.addAttribute("success", false);
            return "rectangleCalc";
        }

        double area = width * height;
        double perimeter = 2 * (width + height);
        model.addAttribute("area", area);
        model.addAttribute("perimeter", perimeter);
        model.addAttribute("success", true);
        model.addAttribute("message", "Calculation successful.");
        return "rectangleCalc";
    }
}
