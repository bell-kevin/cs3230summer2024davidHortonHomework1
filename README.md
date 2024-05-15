<a name="readme-top"></a>

Attempt 1

Visual Studio Code

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework1/blob/main/chatBot.PNG)

Attempt 2

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework1/blob/main/Screenshot%20from%202024-05-14%2022-26-16.png)

IntelliJ IDEA Ultimate Edition

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework1/blob/main/Screenshot%20from%202024-05-14%2022-18-03.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework1/blob/main/Screenshot%20from%202024-05-14%2022-36-35.png)

# CS 3230 Assignment #1

Goal: write a simple program in a legit Java dev environment.

One-time setup instructions (all this stuff you only need to do once this semester):

● If you don’t already have one, please create a github account

● If you haven’t already done this, make sure you can authenticate from your computer on the command
line either by adding an SSH key or granting yourself a personal access token. A personal access token
is easier in some ways and you can set it to expire, so here’s the steps to do that:

○ Login to github

○ Click your icon in the top right and go to Settings

○ Click Developer settings -> Personal access tokens -> Tokens (classic) -> Generate new token

○ Give it a note (like “command line access”) and check everything under “repo”

○ Choose a custom expiration type and set it to at least until some time out in late August, after this
course is finished

○ Copy the value it gives you and put it somewhere safe! You won’t be able to retrieve it again

● Install git: https://git-scm.com/book/en/v2/Getting-Started-Installing-Git

● I will provide each student with a personal repository - clone it with this command (in the directory on your
computer where you want the project to live):

○ “git clone theurlyougetfromme”

○ It will likely ask for your github credentials - use the access token you generated earlier for the
password

● Download the community edition of IntelliJ: https://www.jetbrains.com/idea/download

● Launch IntelliJ and go to File -> Project from Existing Sources -> and double click on the build.gradle file

● Give it a minute to index the files in the project

● In your new IntelliJ project, go to File -> Project Structure -> Project Settings -> Project

● In the SDK drop down, select Add SDK -> Download JDK -> Version = 17 -> Vendor = Amazon Corretto
-> click Download

○ If that’s causing you problems you can also just download openJDK 17.0.2 from here:

https://jdk.java.net/archive/. This process is just more of a pain, especially if you’re on a Mac

● Make sure the SDK is set to “corretto-17” and “Language level” is set to 17

● Click OK

● Give it some time to index the JDK

● In your IntelliJ project go to File -> Project Settings (on a Mac do InteliJ IDEA -> Preferences)

● Go to Build, Execution, Deployment -> Build Tools -> Gradle

● For “Build and run using” and “Run tests using”, select “IntelliJ IDEA” instead of “Gradle”

● For Gradle JVM select “corretto-17”

● Click OK

● That should be it! You won’t need to do any of that again this semester. But to test it...

○ Find the gradle tab (usually off to the right)

○ Drill down to chat-bot -> Tasks -> other -> generateAssignmentFile

○ If that succeeds and you see a file created in your project called “submitToCanvas.asn” then all of
that worked and you are good to go!

----------------------------------------------------------------------------------------------------------
Phew, now that that’s out of the way, here’s the instructions for the actual coding task you need to do
(this process will be roughly the same each week):

● Do “git checkout -b assignment1” from the main branch

● Write some code:

○ Your job is to create a command line program that responds to at least 10 different
questions with at least 10 unique responses. A super dumb chatbot, basically.

○ Each response needs to be specific to the question asked (you can’t just give a random
answer - we’re trying to make it seem smart!)

○ The command line program should prompt for the question and I should be able to type
it in and hit enter to submit my question

○ The program needs to work in a loop so that after it spits out an answer I have the
opportunity to ask as many more questions as I want.

○ The program also needs a way for me as a user to exit the loop. Something like “press
‘q’ to quit” and then when I press q the loop exits and the program stops. Something like
that.

○ I am expecting the source code of your project to have at least 3 .java files which are all
used

○ You can choose the “domain” of the questions asked, but it makes sense to me that they
should all relate to each other somehow. Maybe your chatbot knows a lot about movies,
or the weather, or Tom Hanks, or whatever else

● Double check that the project compiles and everything works

● Stage your changes: git add .

● Commit your changes: git commit -m “write a good commit message here”

● Push your commit: git push -u origin assignment1

● Run the generateAssignmentFile gradle task

● Upload the submitToCanvas.asn file to Canvas

Here’s the rubric for how the 30 total points are divvied up:

Points Item

15 The project compiles

5 There are at least 10 unique answers to at least 10 unique questions

5 The program runs in a loop which the user can exit

5 There are at least 3 .java files used in the execution of the program

-------------------------------------------------------------------------------
== We're Using GitHub Under Protest ==

This project is currently hosted on GitHub.  This is not ideal; GitHub is a
proprietary, trade-secret system that is not Free and Open Souce Software
(FOSS).  We are deeply concerned about using a proprietary system like GitHub
to develop our FOSS project. I have a [website](https://bellKevin.me) where the
project contributors are actively discussing how we can move away from GitHub
in the long term.  We urge you to read about the [Give up GitHub](https://GiveUpGitHub.org) campaign 
from [the Software Freedom Conservancy](https://sfconservancy.org) to understand some of the reasons why GitHub is not 
a good place to host FOSS projects.

If you are a contributor who personally has already quit using GitHub, please
email me at **bellKevin@pm.me** for how to send us contributions without
using GitHub directly.

Any use of this project's code by GitHub Copilot, past or present, is done
without our permission.  We do not consent to GitHub's use of this project's
code in Copilot.

![Logo of the GiveUpGitHub campaign](https://sfconservancy.org/img/GiveUpGitHub.png)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
