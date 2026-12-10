# Dong goi project JSP/Servlet thanh WAR va chay tren Tomcat 10.1
FROM tomcat:10.1-jdk21
WORKDIR /build
COPY src ./src
COPY web ./web
# Tai thu vien JSTL + MySQL Connector tu Maven Central
RUN mkdir -p web/WEB-INF/lib web/WEB-INF/classes \
 && curl -fsSL -o web/WEB-INF/lib/jakarta.servlet.jsp.jstl-api-3.0.2.jar \
   https://repo1.maven.org/maven2/jakarta/servlet/jsp/jstl/jakarta.servlet.jsp.jstl-api/3.0.2/jakarta.servlet.jsp.jstl-api-3.0.2.jar \
 && curl -fsSL -o web/WEB-INF/lib/jakarta.servlet.jsp.jstl-3.0.1.jar \
   https://repo1.maven.org/maven2/org/glassfish/web/jakarta.servlet.jsp.jstl/3.0.1/jakarta.servlet.jsp.jstl-3.0.1.jar \
 && curl -fsSL -o web/WEB-INF/lib/mysql-connector-j-8.4.0.jar \
   https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.4.0/mysql-connector-j-8.4.0.jar \
 && find src -name "*.java" > sources.txt \
 && javac -encoding UTF-8 -cp "/usr/local/tomcat/lib/servlet-api.jar:web/WEB-INF/lib/*" \
      -d web/WEB-INF/classes @sources.txt \
 && cd web && jar cf /usr/local/tomcat/webapps/ROOT.war . \
 && rm -rf /usr/local/tomcat/webapps/ROOT
# Hosting cap cong qua bien PORT; mac dinh 8080
CMD ["sh","-c","sed -i \"s/port=\"8080\"/port=\"${PORT:-8080}\"/\" /usr/local/tomcat/conf/server.xml && catalina.sh run"]
