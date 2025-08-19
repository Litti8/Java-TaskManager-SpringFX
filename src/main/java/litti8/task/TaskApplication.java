package litti8.task;

import javafx.application.Application;
import litti8.task.view.TaskSystemFX;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaskApplication {


	public static void main(String[] args) {
		// SpringApplication.run(TaskApplication.class, args);

		Application.launch(TaskSystemFX.class, args);
	}

}
