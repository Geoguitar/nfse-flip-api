package br.com.nfseflip.modules.synchronization.api;
import br.com.nfseflip.modules.synchronization.repository.SyncJobRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/synchronizations")
public class SyncController {
 private final SyncJobRepository jobs;
 private final RabbitTemplate rabbit;
 public SyncController(SyncJobRepository jobs,RabbitTemplate rabbit){this.jobs=jobs;this.rabbit=rabbit;
 }

 public record CreateSyncRequest(@NotNull UUID companyId,String synchronizationType){

 }
 @PostMapping
 public ResponseEntity<Map<String,Object>> create(@RequestBody @Valid CreateSyncRequest req){
  UUID id=UUID.randomUUID();
  // Persistência do job e publicação devem ser unidos por Outbox transacional antes de produção.
  rabbit.convertAndSend("nfse.sync",
          Map.of("jobId",id.toString(),"companyId",req.companyId()
                  .toString(),"type",Objects.requireNonNullElse(req.synchronizationType(),"INCREMENTAL")));
  return ResponseEntity.accepted()
          .body(Map.of("id",id,"status","QUEUED","message","Solicitação enfileirada; completar persistência via Outbox na próxima etapa."));
 }
}
