package com.logimind.backend.ai;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import java.security.Principal;
import java.time.Instant;
import java.util.List;
@RestController
@RequestMapping("/api/exceptions")
public class ExceptionController {
 private final AiService ai; private final ExceptionRepository repo;
 public ExceptionController(AiService ai,ExceptionRepository repo){this.ai=ai;this.repo=repo;}
 public record Request(@NotNull @Positive Long shipmentId,@NotBlank @Size(max=2000) String issue){}
 public record Decision(@NotBlank String decision){}
 @GetMapping public List<ExceptionCase> list(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public ExceptionCase analyze(@Valid @RequestBody Request req){
  var advice=ai.analyze(req.shipmentId(),req.issue()); var c=new ExceptionCase(); c.shipmentId=req.shipmentId();c.issue=req.issue();c.category=advice.category();c.priority=advice.priority();c.recommendation=advice.recommendation();return repo.save(c);
 }
 @PatchMapping("/{id}/decision") @Transactional public ExceptionCase decide(@PathVariable Long id,@Valid @RequestBody Decision req,Principal principal){
  if(!List.of("APPROVED","REJECTED").contains(req.decision())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid decision");
  var c=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
  if(!c.decision.equals("PENDING")) throw new ResponseStatusException(HttpStatus.CONFLICT,"Already reviewed");
  c.decision=req.decision();c.decidedBy=principal.getName();c.decidedAt=Instant.now();return repo.save(c);
 }
}
