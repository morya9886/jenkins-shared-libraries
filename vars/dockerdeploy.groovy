def call(String imageName) {
  sh """
    docker rm -f ${imageName} || true
    docker run -d --name ${imageName} -p 8081:80 ${imageName}
  """
}
