**AWS 3-Tier Java Web Application Deployment**

**Project Overview**:
This project demonstrates the end-to-end deployment of a production-grade Java web application using AWS 3-Tier Architecture.
The architecture is designed following cloud-native and enterprise best practices, ensuring high availability, scalability, security, and fault tolerance.
The application is deployed using separate presentation, application, and data tiers, each independently scalable and secured, making it suitable for real-world enterprise
workloads.

**“Objectives”**
•	Deploy a highly available Java web application on AWS.
•	Implement Auto Scaling and Load Balancing.
•	Secure infrastructure using network isolation and least-privilege access.
•	Enable monitoring, logging, and fault tolerance.
•	Follow AWS Well-Architected Framework.

**“Key Features”**
•	Multi-AZ Deployment- with automated failover.
•	Auto Scaling Groups- for frontend and backend tiers.
•	Defense-in-Depth Security- using layered controls.
•	Centralized Monitoring & Logging.
•	Optimized Resource Utilization.
•	Automated Backups & Recovery.

**“Architecture Overview”**
 
The application is built using a classic AWS 3-Tier Architecture:

1️⃣ Presentation Tier (Frontend):
•	Nginx Web Servers hosted on EC2,
•	Auto Scaling Group (ASG) for elasticity,
•	Public Network Load Balancer,
•	CloudFront Distribution for static content delivery,
•	Deployed in public subnets.

2️⃣ Application Tier (Backend):
•	Apache Tomcat servers running Java application,
•	Auto Scaling Group,
•	Internal Network Load Balancer,
•	Session management using Amazon ElastiCache,
•	Deployed in private subnets.

3️⃣ Data Tier (Database):
•	Amazon RDS MySQL,
•	Multi-AZ configuration for high availability,
•	Automated backups and point-in-time recovery,
•	Read Replicas for read-heavy workloads,
•	Completely isolated in private subnets.

**Network Architecture**:

**“VPC Design”**

Component                CIDR
  VPC-1              192.168.0.0/16
  VPC-2	             172.32.0.0/16

**“Networking Features**
•	Public and private subnets across multiple Availability Zones.
•	Transit Gateway for secure inter-VPC communication.
•	Internet Gateway for frontend access.
•	NAT Gateway for outbound internet access from private subnets.
•	Security Groups and Network ACLs for traffic control.
 
**“Security Architecture”**
•	IAM Roles with least privilege.
•	Security Groups for instance-level access control.
•	Network ACLs for subnet-level security.
•	Database access restricted to application tier only.
•	No direct internet access to backend or database layers.
•	Encrypted data at rest and in transit.

**“Monitoring & Logging”**
•	Amazon CloudWatch:
     o	EC2 metrics (CPU, Memory, Network),
     o	Auto Scaling health checks.
•	CloudWatch Logs:
     o	Application logs,
     o	System logs.
•	CloudWatch Alarms:
     o	Trigger scaling events,
     o	Alert on anomalies.
     
**“Success Criteria”**
**Requirement	Status**
Application accessible via public URL-----✅

Auto Scaling functional under load-----✅

Database connectivity established-----✅

Monitoring dashboards operational-----✅

Security compliance verified-----✅

**“Deployment Workflow”**
1.	Create VPCs and networking components,
2.	Configure public and private subnets,
3.	Set up Load Balancers,
4.	Launch EC2 instances with Nginx and Tomcat,
5.	Configure Auto Scaling Groups,
6.	Deploy Java application,
7.	Configure RDS MySQL with Multi-AZ,
8.	Enable monitoring and logging,
9.	Validate security and performance.

**“Technologies Used”**
•	AWS EC2
•	AWS VPC
•	Elastic Load Balancer (NLB)
•	Auto Scaling
•	Amazon RDS (MySQL)
•	Amazon ElastiCache
•	Amazon CloudFront
•	Amazon CloudWatch
•	Apache Tomcat
•	Nginx
•	Java (JSP/Servlets)

**“Scalability & High Availability”**
•	Horizontal scaling using Auto Scaling Groups,
•	Load distribution using Network Load Balancers,
•	Database failover using Multi-AZ RDS,
•	Stateless application servers,
•	Caching layer to reduce database load.

**“Best Practices Followed”**
•	AWS Well-Architected Framework,
•	Separation of concerns (3-Tier model),
•	High availability and fault tolerance,
•	Secure by default design,
•	Cost-optimized resource usage.
 
**Conclusion**:
This project demonstrates a real-world, enterprise-ready
AWS 3-Tier Java application deployment.
It highlights scalability, reliability, and security, making it suitable for production environments and professional portfolios.

**LINGAMPALLI SREEVISHNU**
