package JAVA6.LAB2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MyController {
    @RequestMapping({"/", "/poly/url0"})
    public String method0(Model model) { model.addAttribute("message", "Trang Chủ (Cho phép tất cả)"); return "page"; }

    @RequestMapping("/poly/url1")
    public String method1(Model model) { model.addAttribute("message", "URL 1 (Yêu cầu đăng nhập)"); return "page"; }

    @RequestMapping("/poly/url2")
    public String method2(Model model) { model.addAttribute("message", "URL 2 (Yêu cầu quyền USER)"); return "page"; }

    @RequestMapping("/poly/url3")
    public String method3(Model model) { model.addAttribute("message", "URL 3 (Yêu cầu quyền ADMIN)"); return "page"; }

    @RequestMapping("/poly/url4")
    public String method4(Model model) { model.addAttribute("message", "URL 4 (Yêu cầu quyền USER hoặc ADMIN)"); return "page"; }

    @RequestMapping("/access-denied")
    public String accessDenied(Model model) { return "access-denied"; }
}