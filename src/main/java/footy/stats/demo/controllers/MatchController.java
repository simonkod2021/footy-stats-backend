package footy.stats.demo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/matches")
public class MatchController {


    @GetMapping("/")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    
}
