# reservation service

Welcome to the code review challenge

This service is responsible for managing reservations for meeting rooms. The master branch contains code following all best practices but only implements the feature to get details of a room.

There is an open PR that adds an endpoint to reserve seats of a given room. The business requirements of the new endpoint are defined in the PR description.

The service uses [layered architecture](https://martinfowler.com/bliki/PresentationDomainDataLayering.html)

Your task is to review the open PR as if you were to approve it for deployment to a production environment. We expect you to do the review in github with comments on the PR, and then we'll discuss your review during the technical interview.

We are looking for your opinion on the following topics:

- Does the new code follow the architecture of the existing codebase?
- Does the code use Spring Boot 3 and Java 21 best practices?
- Is there sufficient testing?
- Does the PR implement the business requirements correctly?

Good luck!

## local / test dependencies

- java 21
- maven
- docker / docker-compose
