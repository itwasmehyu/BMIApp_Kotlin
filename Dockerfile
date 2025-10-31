# 1️⃣ Image cơ bản: Ubuntu + JDK 17
FROM ubuntu:22.04

# 2️⃣ Cài Java, wget, unzip, git
RUN apt-get update && apt-get install -y openjdk-17-jdk wget unzip git

# 3️⃣ Cài Android SDK Command-line tools
ENV ANDROID_SDK_ROOT=/sdk
RUN mkdir /sdk && \
    wget https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip -O /cmdtools.zip && \
    unzip /cmdtools.zip -d /sdk/cmdline-tools && \
    mv /sdk/cmdline-tools/cmdline-tools /sdk/cmdline-tools/latest && \
    rm /cmdtools.zip

# 4️⃣ Cài các gói SDK cơ bản (platform-tools, build-tools, platforms)
RUN yes | /sdk/cmdline-tools/latest/bin/sdkmanager --sdk_root=/sdk \
    "platform-tools" "platforms;android-34" "build-tools;34.0.0"

# 5️⃣ Thêm SDK vào PATH
ENV PATH=$PATH:/sdk/platform-tools:/sdk/build-tools/34.0.0

# 6️⃣ Copy toàn bộ source code app vào container
WORKDIR /app
COPY . .

# 7️⃣ Build app (tạo file APK)
RUN ./gradlew assembleDebug

CMD ["./gradlew", "assembleDebug"]
