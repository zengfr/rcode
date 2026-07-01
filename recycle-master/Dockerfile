# JDK 21 运行镜像
FROM eclipse-temurin:21-jre-alpine

# 设置时区
RUN apk add --no-cache tzdata && \
    cp /usr/share/zoneinfo/Asia/Shanghai /etc/localtime && \
    echo "Asia/Shanghai" > /etc/timezone

# 创建应用目录
WORKDIR /app

# 复制编译好的 jar 包（不包含源代码）
COPY recycle-admin/target/recycle-admin.jar ./recycle-admin.jar

# 暴露端口
EXPOSE 8092

# JVM 参数调优
ENV JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC"

# 启动命令
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar recycle-admin.jar"]
