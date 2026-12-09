package dev.trackr.api;
import jakarta.validation.Valid; import jakarta.validation.constraints.NotBlank; import jakarta.validation.constraints.NotEmpty; import jakarta.validation.constraints.Size; import java.util.*; import java.util.regex.Pattern; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/skills") public class SkillsController {
 public record MatchRequest(@NotBlank @Size(max=20000) String jobDescription,@NotEmpty @Size(max=100) List<@NotBlank String> skills){}
 public record MatchResult(List<String> matched,List<String> missing,double matchPercent){}
 @PostMapping("/match") public MatchResult match(@Valid @RequestBody MatchRequest request){String text=request.jobDescription().toLowerCase(Locale.ROOT);List<String> matched=new ArrayList<>(),missing=new ArrayList<>();for(String s:request.skills()){String skill=s.trim();if(skill.isEmpty())continue;String escaped=Pattern.quote(skill.toLowerCase(Locale.ROOT));if(Pattern.compile("(?<![\\p{L}\\p{N}+#.])"+escaped+"(?![\\p{L}\\p{N}+#.])").matcher(text).find())matched.add(skill);else missing.add(skill);}int total=matched.size()+missing.size();return new MatchResult(matched,missing,total==0?0:Math.round(matched.size()*1000.0/total)/10.0);}
}
