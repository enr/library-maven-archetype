// The archetype plugin does not keep file permissions: make the Maven wrapper
// and the .sdlc scripts executable in the generated project.
def projectDir = new File(request.outputDirectory, request.artifactId)
def executables = [new File(projectDir, 'mvnw')]
def sdlcDir = new File(projectDir, '.sdlc')
if (sdlcDir.isDirectory()) {
  sdlcDir.eachFile { executables << it }
}
executables.findAll { it.isFile() }.each { it.setExecutable(true, false) }
