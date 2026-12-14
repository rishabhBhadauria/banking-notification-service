FROM amazoncorretto:21
LABEL authors="rishabh"

EXPOSE 8082

ADD ../build/libs/notification.jar notification.jar

ENTRYPOINT ["java", "-jar", "notification.jar"]