package footy.stats.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import footy.stats.demo.services.StandingService;

@RestController
@RequestMapping("/standings")
public class StandingsController {
    
    @Autowired
    private StandingService standingService;
    
    @GetMapping("/PL")
    public Object getPLStandings() {
        return standingService.getPremierLeagueStandings();
    }
}
