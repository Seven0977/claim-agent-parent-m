import { origin } from "@origin/ci";

const mavenInputs = [
  "pom.xml",
  "**/pom.xml",
  "**/src/**",
  "docker-compose.yml",
  "deploy/**",
  "origin.ci.ts",
];

origin({
  on: { pull_request: true, push: { branches: ["main"] } },
  jobs: {
    package: {
      image: "maven:3.9.9-eclipse-temurin-21",
      inputs: mavenInputs,
      timeout: "30m",
      steps: ["mvn -B -pl claim-bootstrap -am -DskipTests package"],
    },
    test: {
      image: "maven:3.9.9-eclipse-temurin-21",
      inputs: mavenInputs,
      capabilities: ["docker"],
      timeout: "40m",
      steps: ["mvn -B -pl claim-bootstrap -am test"],
    },
  },
});
