# AWS Java Training Project

A personal Java learning project that explores the AWS SDK through automated examples for Amazon S3 and Amazon SQS. It was originally created as a training exercise and is preserved here as a portfolio artifact.

## What it demonstrates

- Creating, listing, and deleting S3 buckets and object prefixes
- Uploading and downloading objects with the S3 Transfer Manager
- BDD scenarios with Cucumber and JUnit
- Creating, listing, sending to, reading from, and deleting SQS queues/messages
- Using the AWS default credential provider chain rather than committing credentials

## Tech stack

- Java 11
- Maven
- AWS SDK for Java 1.x
- Cucumber 7 and JUnit

## Prerequisites

- Java 11 or newer
- Maven 3.6 or newer
- An AWS account and credentials with only the permissions required for the operation you run

Credentials are resolved by the [AWS default credential provider chain](https://docs.aws.amazon.com/sdk-for-java/v1/developer-guide/credentials.html). For local development, configure the AWS CLI (`aws configure`) or supply environment variables. Never commit access keys, profiles, or `.env` files.

## Build

```bash
mvn test-compile
```

## Important: cloud resources and cost

These are integration-style training tests, not unit tests. They may create or delete real S3 buckets, objects, and SQS queues in the configured AWS account; AWS charges may apply. Review the bucket names and operations in `src/test/java` and the Cucumber feature files before executing tests. Use a dedicated sandbox account and remove any resources after experimenting.

## Project structure

```text
src/test/java/aws/   S3 helpers, Cucumber steps, and runner
src/test/java/sqs/   SQS service examples
src/test/resources/  Cucumber features and upload fixture
```

## Notes

This project intentionally uses AWS SDK for Java 1.x because it reflects the original learning work. For new production applications, prefer AWS SDK for Java 2.x.
