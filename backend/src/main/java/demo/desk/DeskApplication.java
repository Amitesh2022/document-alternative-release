package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Visitor permit application PDF","Permit publishing","Permit service","Reported","ALT-17",LocalDate.now().plusDays(2),"Prepare an equivalent HTML page for the public form.",0,2));
  repo.insert("2",new DeskRecord.Input("District newsletter supplement","District editors","Community information","Testing","ALT-18",LocalDate.now().plusDays(6),"Compare headings and the reading sequence against the source.",1,3));
  repo.insert("3",new DeskRecord.Input("Library booking instructions","Library web team","Library services","Released","ALT-19",LocalDate.now().plusDays(10),"The publisher tested the HTML reading order and links before release.",3,3));
  repo.insert("4",new DeskRecord.Input("Permit renewal schedule","Permit service","Permit service","Reported","ALT-21",LocalDate.now().plusDays(14),"Confirm that the print document still points to the equivalent page.",1,2));
  repo.insert("5",new DeskRecord.Input("Festival wayfinding sheet","Event editors","Community information","Testing","ALT-22",LocalDate.now().plusDays(18),"Check the alternative wording for the sample map instructions.",2,3));
  repo.insert("6",new DeskRecord.Input("Library class registration","Learning services","Library services","Released","ALT-23",LocalDate.now().plusDays(22),"The team tested both sample alternatives with the approved checklist.",2,2));
  }};
 }
}
