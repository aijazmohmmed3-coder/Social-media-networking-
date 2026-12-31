# Social Media Network (Java Collection Framework)

A menu-driven console app that simulates the basics of a social network.

## Features
- Register and log in by username (no passwords)
- Send, accept and reject friend requests
- Create posts and view a news feed (newest first)
- Like, unlike and comment on posts
- View friends and profile

## Collections used
| Collection | Purpose |
|---|---|
| HashMap | Users, friend sets and request lists by username |
| HashSet | Friends and likes (no duplicates) |
| LinkedList | Pending requests in arrival order |
| ArrayList | Posts and comments |
| Iterator | Safe removal of processed requests |

## Run
Requires JDK 8 or later.

    javac SocialMediaNetwork.java
    java SocialMediaNetwork

Data is kept in memory and is lost when the program exits.

## Future improvements
File or database storage, password login, friend suggestions, GUI.

## Team
Moosa Mamoon Ibrahim, Mansanpally Ranjith, Manne Akhil Charan, Mohammed Aijaz Ahmed

Guide: Mrs. P Chaitanya, Narsimha Reddy Engineering College
