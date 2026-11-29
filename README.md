#### 🚀 Spring Boot Microservices: Eureka Discovery, OpenFeign & Resilience4j

 

A production-ready reference architecture demonstrating **Service Discovery** with Netflix Eureka, **Declarative REST Calls** with Spring Cloud OpenFeign, and **Fault Tolerance** (Circuit Breaker, Retry, and Fallback) using Resilience4j. 

#### 📐 System Architecture

Show Code

Hide Code

Download diagram SVG

FLOWCHART

graph LR
Client([Client / Postman]) --> Consumer[Consumer Service :8082]
Consumer -- "1. Fetch Registry" --> Eureka[(Eureka Discovery Server :8761)]
Provider[Provider Service :8081] -- "1. Register Instance" --> Eureka
Consumer -- "2. OpenFeign + Resilience4j" --> Provider
Consumer -. "3. Fallback (On Failure)" .-> Fallback[[Fallback Handler]]

Use code with caution.

Copy code text to clipboard.

#### 🧩 Microservices Breakdown

Service NameDefault PortRole & Responsibility
****discovery-server****
8761Netflix Eureka Server acting as the central service registry.
****provider-service****
8081Downstream service exposing REST APIs and registering with Eureka.
****consumer-service****
8082Upstream service calling provider-service via OpenFeign protected by Resilience4j.

#### 🛠️ Tech Stack

* **Language:** Java 17 / 21
* **Framework:** Spring Boot 3.x
* **Service Registry:** Spring Cloud Netflix Eureka
* **Inter-Service Communication:** Spring Cloud OpenFeign
* **Fault Tolerance:** Resilience4j (CircuitBreaker, Retry, Fallback)
* **Monitoring:** Spring Boot Actuator
* **Build Tool:** Maven

#### ⚡ Quick Start

#### 1. Prerequisites

* **JDK 17+** installed
* **Maven 3.8+** installed
* Git

#### 2. Clone the Repository

bash

git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name

Use code with caution.

Copy code text to clipboard.

#### 3. Run Services (Follow Startup Order)

Start the Eureka server first so downstream and upstream services can register cleanly. 

bash

# Terminal 1: Start Eureka Discovery Server
cd discovery-server
mvn spring-boot:run

# Terminal 2: Start Provider Service
cd provider-service
mvn spring-boot:run

# Terminal 3: Start Consumer Service
cd consumer-service
mvn spring-boot:run

Use code with caution.

Copy code text to clipboard.

🌐 **Eureka Dashboard:** Open http://localhost:8761 in your browser to confirm both PROVIDER-SERVICE and CONSUMER-SERVICE are registered with status UP. 

#### ⚙️ Key Configurations

#### 💻 Implementation Highlights

#### Enable Discovery & Feign

java

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class ConsumerApplication {
public static void main(String[] args) {
SpringApplication.run(ConsumerApplication.class, args);
}
}

Use code with caution.

Copy code text to clipboard.

#### Feign Client Interface with Fallback

java

@FeignClient(name = "provider-service", fallback = ProviderClientFallback.class)
public interface ProviderClient {

    @GetMapping("/api/v1/data")
    String getProviderData();
}

Use code with caution.

Copy code text to clipboard.

#### Fallback Implementation

java

@Component
public class ProviderClientFallback implements ProviderClient {

    @Override
    public String getProviderData() {
        return "⚠️ Fallback Response: Provider service is currently unavailable. Please try again later.";
    }
}

Use code with caution.

Copy code text to clipboard.

#### 🧪 Testing Circuit Breaker & Fallback

1. **Happy Path:** 

  * Ensure all 3 services are running.
* Send a GET request to http://localhost:8082/api/v1/consume.
* **Result:** Returns live data from provider-service.
2. **Simulate Failure (Fallback & Retry):** 

  * Stop provider-service (Ctrl + C).
* Hit GET http://localhost:8082/api/v1/consume again.
* **Result:** Resilience4j retries the call (maxAttempts: 3) and then executes ProviderClientFallback, returning the fallback message instead of a 500 Internal Server Error.
3. **Verify Circuit Breaker State:** 

  * Send 5+ consecutive failed requests to cross the 50% failure threshold.
* Inspect the circuit state at: 

http

GET http://localhost:8082/actuator/circuitbreakers

Use code with caution.

Copy code text to clipboard.
* **Result:** State changes from CLOSED ➔ OPEN (requests fail fast without waiting for network timeouts) ➔ HALF_OPEN after 10s.

#### 📂 Repository Structure

Show Code

Hide Code

Download diagram SVG

ASCII

├── discovery-server/          # Netflix Eureka Server
├── provider-service/          # Downstream REST Microservice
├── consumer-service/          # Upstream Microservice (OpenFeign + Resilience4j)
└── README.md

Use code with caution.

Copy code text to clipboard.

#### 🤝 Contributing

1. Fork the project
2. Create your feature branch (git checkout -b feature/AmazingFeature)
3. Commit your changes (git commit -m 'Add some AmazingFeature')
4. Push to the branch (git push origin feature/AmazingFeature)
5. Open a Pull Request