<h1 align="center">MOM’s Care – Wearable IoT Maternal Health Monitoring System</h1>

<p align="center">
  <b>Note:</b> Code will be available soon...
</p>

<hr>

<h2>About the Project</h2>

<p>
MOM’s Care is a <b>Wearable IoT + Mobile APP</b> designed for pregnant women, especially in rural and underserved areas.
</p>

<p>
The pregnant woman wears an <b>IoT-integrated smart belt</b> that continuously monitors both maternal and fetal health conditions in real time.
</p>

<h3>Fetal Monitoring</h3>
<ul>
  <li>Baby movement tracking</li>
  <li>Kick count monitoring</li>
  <li>Fetal position detection</li>
  <li>Amniotic fluid/water level monitoring</li>
  <li>Temperature monitoring</li>
</ul>

<h3>Mother Health Monitoring</h3>
<ul>
  <li>Blood pressure monitoring</li>
  <li>Heart rate tracking</li>
  <li>Oxygen level monitoring</li>
  <li>Body temperature monitoring</li>
  <li>Daily activity tracking</li>
</ul>

<p>
The collected sensor data is sent to the cloud database through the IoT device using WiFi/Bluetooth connectivity.
</p>

<p>
The data is then displayed in the <b>Android mobile application</b>, where mothers can track their health reports and pregnancy status.
</p>

<p>
If any abnormal condition or risk is detected, the system automatically sends <b>alerts to doctors, healthcare workers, and family members</b> for immediate action.
</p>

<p>
This helps ensure early medical intervention and improves maternal healthcare accessibility in remote areas.
</p>

<hr>

<h2>Project Logo</h2>

<p align="center">
  <img width="300" height="300" alt="MomsCare Logo" 
  src="https://github.com/user-attachments/assets/8f9aaa08-9576-4aad-896a-156135dae651" />
</p>

<h2>Problem Statement</h2>

<ul>
  <li>~287,000 women die annually due to pregnancy-related complications (WHO 2023)</li>
  <li>94% of maternal deaths occur in low & middle-income countries</li>
  <li>India’s Maternal Mortality Ratio: 97 per 100,000 live births</li>
  <li>3 million pregnancies occur annually in Bangladesh</li>
  <li>Maternal monitoring cost: BDT 12,800 crore/year</li>
</ul>

<p>
MOM’s Care aims to provide an affordable and scalable healthcare monitoring solution.
</p>

<hr>

<h2>Key Features</h2>

<ul>
  <li>Wearable health monitoring device</li>
  <li>Tracks blood pressure, heart rate, oxygen level, temperature</li>
  <li>Fetal movement tracking</li>
  <li>AI risk prediction (Green / Yellow / Red alerts)</li>
  <li>Cloud database storage</li>
  <li>Doctor/JSSK notification system</li>
  <li>Hospital referral support</li>
</ul>

<hr>

<h2>System Workflow</h2>

<ul>
  <li>Wearable device measures maternal vitals</li>
  <li>Mobile app records vitals and fetal kick count</li>
  <li>AI calculates health risks</li>
  <li>Cloud securely stores patient data</li>
  <li>Doctors receive alerts and provide instructions</li>
  <li>Hospital referral for emergency situations</li>
</ul>

<hr>

<h2>System Architecture</h2>

<h3>Hardware (Data Collection)</h3>
<ul>
  <li>MPU6050 → Baby movement tracking</li>
  <li>DS18B20 → Temperature sensor</li>
  <li>MPX5050 → Blood pressure monitoring</li>
  <li>Inflatable cuff</li>
</ul>

<h3>Processing Layer</h3>
<ul>
  <li>ESP32</li>
  <li>Arduino Nano</li>
  <li>Raspberry Pi</li>
</ul>

<h3>Connectivity</h3>
<ul>
  <li>WiFi</li>
  <li>Bluetooth</li>
</ul>

<hr>

<h2>Tech Stack</h2>

<ul>
  <li>Android</li>
  <li>Java</li>
  <li>Kotlin</li>
  <li>XML</li>
  <li>Firebase Firestore</li>
  <li>Firebase Realtime Database</li>
  <li>Firebase Storage</li>
  <li>MPAndroidChart</li>
  <li>AES-256 Security</li>
</ul>

<hr>

<h2>Development Roadmap</h2>

<ul>
  <li>Phase 1: Prototype wearable device + basic app</li>
  <li>Phase 2: Cloud integration + AI model development</li>
  <li>Phase 3: Pilot test with 50 women in rural Tamil Nadu</li>
  <li>Phase 4: Evaluate and improve system</li>
</ul>

<hr>

<h2>Application Screens</h2>

<h3>Dashboard</h3>

<p align="center">
  <img width="300" alt="Dashboard" 
  src="https://github.com/user-attachments/assets/72e45ae7-4e37-4a6c-8096-7c6262cb254d" />
</p>

<h3>Additional Screens</h3>

<p align="center">
  <img width="220" alt="Screen 1" 
  src="https://github.com/user-attachments/assets/8fd686f5-77b0-4f8b-8c9d-7211ecbe7a91" />

  <img width="220" alt="Screen 2" 
  src="https://github.com/user-attachments/assets/ef113b7d-d2cf-4dd8-93a2-df4c91f71751" />
</p>

<hr>

<h2>Architecture Diagram</h2>

<p align="center">
  <img width="700" alt="Architecture Diagram" 
  src="https://github.com/user-attachments/assets/e57a8b38-a732-44e9-9167-a0e52a486e77" />
</p>

<hr>

<h2>IoT Prototype</h2>

<p align="center">
  <img width="600" alt="IoT Prototype" 
  src="https://github.com/user-attachments/assets/27a2124f-df93-47f0-82a9-809aac24d903" />
</p>

<hr>

<h2>Future Goal</h2>

<p>
To improve maternal healthcare accessibility in rural areas through IoT, AI, and mobile health technology.
</p>

<hr>
