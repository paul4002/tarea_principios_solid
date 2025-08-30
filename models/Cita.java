package models;
import java.time.LocalDateTime;

public class Cita {
  private Long id;
  private Long idPaciente;
  private Long idDoctor;
  private LocalDateTime fechaCreacion;
  private EstadoCita estado;
  private String resumenConsulta;

}
