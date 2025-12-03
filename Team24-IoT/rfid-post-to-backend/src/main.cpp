#include <Adafruit_GFX.h>
#include <Adafruit_SH1106.h>
#include <Arduino.h>
#include <Fonts/FreeMono9pt7b.h>
#include <MFRC522.h>
#include <SPI.h>
#include <WiFi.h>
#include <Wire.h>
#include <HTTPClient.h>

// config
#include "config.h"

//buttons for play and stop

#define STOP_BUTTON_PIN 13
bool stopButtonState = false;

#define PLAY_BUTTON_PIN 14
bool playButtonState = false;

#define SKIP_BUTTON_PIN 25
bool skipButtonState = false;





#define DC_MOTOR_PIN 33
bool isPlaying = false;



#define SS_PIN 15
#define RST_PIN 5
MFRC522 mfrc522(SS_PIN, RST_PIN);

// oled display

#define OLED_SDA 21
#define OLED_SCL 22
#define i2C_ADDRESS 0x3C
Adafruit_SH1106 display;

#define pinRelay 2  
String rfidUID;     

HTTPClient http;


String get_byte_array(byte *buffer, byte bufferSize) {
    String data;

    for (byte i = 0; i < bufferSize; i++) {
        data += String(buffer[i], HEX);
    }

    return data;
}

void letMotorSpin(){
    //digitalWrite(DC_MOTOR_PIN, HIGH);
    Serial.println("Motor should be spinning");
   
    analogWrite(DC_MOTOR_PIN, 200);
    
    
}

void stopMotorSpin(){
    //digitalWrite(DC_MOTOR_PIN, LOW);
    analogWrite(DC_MOTOR_PIN, 0);
    Serial.println("Motor should be stopped now");
}


void makeHttpPlayRequest(String rfidUID) {
    http.begin(String(backend_url) + "songs/" + String(rfidUID));
    http.addHeader("Content-Type", "application/x-www-form-urlencoded");
    int httpCode = http.POST("");

    Serial.println();
    Serial.println("[HTTP] request");
    Serial.println();

    if (httpCode > 0) {
        Serial.printf("Request successful. HTTP code: %d\n", httpCode);
        
    } else {
        Serial.printf("Request failed. Error: %s\n", http.errorToString(httpCode).c_str());
    }

    http.end();
    Serial.println();
    Serial.println("[HTTP] request done");
    Serial.println();
}

void makeHttpSongPauseRequest() {
    
    http.begin(String(backend_url) + "songs/toggle");
    http.addHeader("Content-Type", "application/x-www-form-urlencoded");
    int httpCode = http.POST(""); 

    Serial.println();
    Serial.println("[HTTP] POST request to /songs/toggle");
    Serial.println();

    if (httpCode > 0) {
        Serial.printf("Request successful. HTTP code: %d\n", httpCode);
        if (isPlaying) {
            stopMotorSpin();
            isPlaying = false;
        } else {
            letMotorSpin();
            isPlaying = true;
        }
    } else {
        Serial.printf("Request failed. Error: %s\n", http.errorToString(httpCode).c_str());
    }

    http.end();
    Serial.println("[HTTP] request done");
    Serial.println();
}


void makeHttpSongStopRequest() {
    
    http.begin(String(backend_url) + "songs/stop");
    http.addHeader("Content-Type", "application/x-www-form-urlencoded");
    int httpCode = http.POST(""); 

    Serial.println();
    Serial.println("[HTTP] POST request to /songs/stop");
    Serial.println();

    if (httpCode > 0) {
        Serial.printf("Request successful. HTTP code: %d\n", httpCode);
    } else {
        Serial.printf("Request failed. Error: %s\n", http.errorToString(httpCode).c_str());
    }

    http.end();
    Serial.println("[HTTP] request done");
    Serial.println();
}



void makeHttpSongSkipRequest() {
    
    http.begin(String(backend_url) + "songs/skip");
    http.addHeader("Content-Type", "application/x-www-form-urlencoded");
    int httpCode = http.POST(""); 

    Serial.println();
    Serial.println("[HTTP] POST request to /songs/skip");
    Serial.println();

    if (httpCode > 0) {
        Serial.printf("Request successful. HTTP code: %d\n", httpCode);
    } else {
        Serial.printf("Request failed. Error: %s\n", http.errorToString(httpCode).c_str());
    }

    http.end();
    Serial.println("[HTTP] request done");
    Serial.println();
}





 void connectToWiFi() {
    display.clearDisplay();
    display.setCursor(0, 10);
    display.println("Connecting WiFi...");
    display.display();

    Serial.println("Connecting to WiFi...");
    WiFi.begin("ucll-integratieproject","aesheiSei8uaMiag" );

    unsigned long startAttemptTime = millis();
    const unsigned long wifiTimeout = 10000; // 10 seconds timeout

    while (WiFi.status() != WL_CONNECTED && millis() - startAttemptTime < wifiTimeout) {
        delay(500);
        Serial.print(".");
    }

    if (WiFi.status() == WL_CONNECTED) {
        String ip = WiFi.localIP().toString();
        Serial.printf("\nWiFi connected, IP: %s\n", ip.c_str());

        display.clearDisplay();
        display.setCursor(0, 10);
        display.println("WiFi connected!");
        display.setCursor(0, 40);
        display.print("IP: ");
        display.println(ip);
        display.display();
        delay(500);
    } else {
        Serial.println("\nWiFi connection FAILED");
        display.clearDisplay();
        display.setCursor(0, 10);
        display.println("WiFi FAILED!");
        display.display();
    }
}

void checkPlayButton() {
    if ((digitalRead(PLAY_BUTTON_PIN) == LOW) && (playButtonState == false)) {
        playButtonState = true;
        makeHttpSongPauseRequest();
    } else if ((digitalRead(PLAY_BUTTON_PIN) == HIGH) && (playButtonState == true)) {
        playButtonState = false;
    }
}

void checkStopButton() {
    if ((digitalRead(STOP_BUTTON_PIN) == LOW) && (stopButtonState == false)) {
        stopButtonState = true;
        makeHttpSongStopRequest();
        rfidUID = ""; // In case of stop, reset the rfidUID, so the rfid can be read again afterwords
        stopMotorSpin();
    } else if ((digitalRead(STOP_BUTTON_PIN) == HIGH) && (stopButtonState == true)) {
        stopButtonState = false;
    }
}

void checkSkipButton() {
    if ((digitalRead(SKIP_BUTTON_PIN) == LOW) && (skipButtonState == false)) {
        skipButtonState = true;
        makeHttpSongSkipRequest();
        rfidUID = ""; // In case of stop, reset the rfidUID, so the rfid can be read again afterwords
    } else if ((digitalRead(SKIP_BUTTON_PIN) == HIGH) && (skipButtonState == true)) {
        skipButtonState = false;
    }
}

void setup() {
    Serial.begin(115200);
    SPI.begin();

    pinMode(pinRelay, OUTPUT);
    pinMode(DC_MOTOR_PIN, OUTPUT);

    digitalWrite(pinRelay, LOW);
    stopMotorSpin();
    
    pinMode(PLAY_BUTTON_PIN, INPUT_PULLUP);
    pinMode(STOP_BUTTON_PIN, INPUT_PULLUP);
    pinMode(SKIP_BUTTON_PIN, INPUT_PULLUP);

    mfrc522.PCD_Init();
    display.begin(SH1106_SWITCHCAPVCC, i2C_ADDRESS);
    display.clearDisplay();
    display.setFont(&FreeMono9pt7b);
    display.setTextSize(1);
    display.setTextColor(WHITE);
    display.setCursor(0, 10);

    connectToWiFi();
    display.clearDisplay();
    display.setCursor(0, 10);
    display.println("Scan card or tag...");
    display.display(); 
    Serial.println("Scan card or tag...");

    

                
}

void loop() {
    checkPlayButton();
    checkStopButton();
    checkSkipButton();
    if (!mfrc522.PICC_IsNewCardPresent())
        return;

    // Select one of the cards
    if (!mfrc522.PICC_ReadCardSerial())
        return;

    String newRfidUID = get_byte_array(mfrc522.uid.uidByte, mfrc522.uid.size);

    if (newRfidUID != rfidUID) {  // If new RFID is found (has to be different from the last one)
        rfidUID = newRfidUID;
        Serial.print("new rfid UID: " + rfidUID);
        Serial.println();
        Serial.print(F("PICC type: "));
        MFRC522::PICC_Type piccType = mfrc522.PICC_GetType(mfrc522.uid.sak);
        Serial.println(mfrc522.PICC_GetTypeName(piccType));
        display.clearDisplay();
        makeHttpPlayRequest(newRfidUID);
        Serial.println("httpplayrequest sent with" + newRfidUID);


        digitalWrite(pinRelay, HIGH);
        delay(1000);
        digitalWrite(pinRelay, LOW);
        
    }
}