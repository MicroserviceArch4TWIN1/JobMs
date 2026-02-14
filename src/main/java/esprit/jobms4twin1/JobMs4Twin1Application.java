package esprit.jobms4twin1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class JobMs4Twin1Application {

	public static void main(String[] args) {
		SpringApplication.run(JobMs4Twin1Application.class, args);
	}

}
