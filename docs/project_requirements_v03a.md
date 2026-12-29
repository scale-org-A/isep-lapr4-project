# 1 IntegraƟve Project of the 4th Semester

## 2 Licenciatura em Engenharia InformáƟca, ISEP - 2024/2025 Porto,

## 3 May, 2025

## 4

## 5 Version 3a

## 6

## 7

## 8

## 9 Course coordinators

## 10

11 Angelo MarƟns (AMM) – LAPR

12 Ana Madureira (AMD) - LPROG

13 André Moreira (ASC) - RCOMP

14 Luis Nogueira (LMN) - SCOMP

15 Paulo Sousa (PAG) – EAPLI

16

## 17 Other contributors

18 Margarida Afonso (AFO)

19

20


## 1 1 Context

2 In the 2024-2025 academic year, the fourth semester (i.e. 2nd year, 2nd semester) of the Degree in
3 InformaƟcs Engineering (LEI) of the InsƟtuto Superior de Engenharia do Porto (ISEP) adopts a Project-
4 Based Learning (PBL) learning process based on the development of a single project integraƟng all
5 units of the semester: ApplicaƟons Engineering (EAPLI), Laboratory and Project IV (LAPR4), Languages
6 and Programming (LPROG), Computer Networks (RCOMP) and Computer Systems (SCOMP). The
7 project, common to all course units, consists of developing the system described in this document in
8 accordance with the general procedures also described in this document.
9 To develop the project, students must form groups/work teams common to all UC. The objecƟve is to
10 obtain an integrated soluƟon, i.e., a single system encompassing the various components developed.

11 The operaƟng rules indicated in this document on working methodology and the formaƟon of work
12 teams are guidelines that cover the main exisƟng scenarios. SituaƟons other than those menƟoned in
13 this document must be presented to the regent (RUC) of LAPR4, that together with the RUC of the
14 remaining UCs, will decide how to proceed in that specific scenario.

15 It is important to highlight that the development of project should follow the best pracƟces acquired
16 in the previous semesters, as well as best pracƟces acquired/deepened throughout this semester. The
17 applicaƟon of these best pracƟces is an integral part of the assessment criteria of the final project.


## 1 2 Rules

```
2 In the development of project it is mandatory to apply the knowledge and skills acquired in all the
3 semester’s UC in an integrated and phased manner as presented in Table 1 (the “X” indicates that the
4 UC parƟcipates in the respecƟve project sprint).
5 The development of project will take place primarily in the PL classes of each UC (including LAPR4),
6 which are dedicated the resoluƟon of problems and applicaƟons of techniques related with the
7 contents of each UC. Students must follow the indicaƟons of their UC teachers regarding the
8 specificiƟes of each UC in the context of the project. In addiƟon, parts of the project must be developed
9 outside of class Ɵme.
```
```
EAPLI LPROG RCOMP SCOMP LAPR
```
```
Sprint 1 X X
```
```
Sprint 2 X X X X
```
```
Sprint 3 X X X X X
```
10 Table 1 – UC parƟcipaƟng in each sprint

11 Deadlines (commit on GitHub before):

12  Sprint 1 – 6th April 2025, 20:
13  Sprint 2 – 18th May 2025, 20:
14  Sprint 3 – 15th June 2025, 20:

### 15 2.1 Teams

16 The project is carried out by teams of 4 students of the same PL class having all the units of the
17 semester, as depicted in Table 2. Each team will operate as an independent development team and
18 the focus should always be on the project as a whole, not in each UC individually.

19

```
EAPLI LPROG RCOMP SCOMP LAPR
```
```
Student 1 X X X X X
Student 2 X X X X X
```
```
Student 3 X X X X X
```
```
Student 4 X X X X X
```
```
Total per UC 4 4 4 4 4
```
20 Table 2 – Usual scenario for team composiƟon

21 However, considering the diversity of LEI students enrolled in the 4th semester, other team
22 composiƟons may be accepted. If the team members aren’t enrolled in all courses, the number of
23 team members can go up to 5 students and should be ensured is that there are at least 3 students
24 enrolled in each of the UCs.

25 Special situaƟons must be presented to the LAPR4 RUC, which together with the RUCs of the remaining
26 UCs, will decide how to proceed in those specific scenarios.


```
1 The students should create the teams during pracƟcal classes in the first two weeks (especially in
2 LAPR4), request to the LAPR4 PL teacher to pre-validate/accept the group and then submit it in
3 Moodle. The team is responsible for the accuracy of the informaƟon submiƩed in Moodle.
```
```
4 There will be a repository in Github for each team. These repositories will be created in the context of
5 a Github classroom. The teams will receive informaƟon regarding the creaƟon of the repository. Failure
6 to comply with the instrucƟons may negaƟvely affect the team’s assessment and the grades. Regarding
7 repository maintenance, as per best pracƟces, Github should be updated on a regular basis as work
8 progresses (e.g. daily updates). Failure to comply – such as doing only 1 or 2 submissions per week,
9 will negaƟvely affect the team’s assessment and the grades.
```
### 10 2.2 Work methodology

11 At the beginning of each sprint, a set of user stories indicaƟng the work to be carried out by the team
12 during the sprint is made available. Thus, the team's responsibility (per sprint):

13 • analyse this informaƟon and, if necessary, request clarificaƟons in a Ɵmely manner.
14 FuncƟonal quesƟons (which allow, for example, to clarify acceptance criteria) should be
15 asked in sessions with the Client (LAPR4 RUC);
16 • correctly apply the engineering process and its different acƟviƟes (e.g., analysis, design,
17 implementaƟon, tests, implantaƟon), leaving the necessary evidence;
18 • carry out a planning of the tasks to be carried out that takes into account both the sprint
19 objecƟves and the existence of possible dependencies between tasks and, whenever
20 necessary, review and change the planning carried out previously;
21 • carry out a balanced division of tasks (e.g., in terms of effort, knowledge and complexity)
22 among all team members in order to ensure that any element from the team is able to
23 describe and explain how a certain requirement has been implemented/saƟsfied in the
24 system and also be able to implement requested changes (e.g., in an assessment).

25 Please note that it is not intended nor acceptable for each team member to dedicate themselves just
26 the realizaƟon of tasks that require the applicaƟon of knowledge of a single UC (e.g., EAPLI or SCOMP).
27 On the contrary, each element must parƟcipate in tasks that require the applicaƟon of knowledge from
28 all the UCs in which he/she is enrolled. Students enrolled in LAPR4 must implement requirements from
29 all UCs of the semester.

30 Students not enrolled in LAPR4 may not be involved in the implementaƟon of requirements from UCs
31 they are not enrolled in, but they must be able to discuss the whole project.

32 It is also important to emphasize that it is everyone's responsibility to ensure the smooth running of
33 the team. In the event of conflict, it should first be addressed by the team. If the team fails to solve
34 the problem, help should be asked to the LAPR4 PL teacher responsible for monitoring the team.

35 The team must work regularly (several Ɵmes a week) and provide evidence of this in Github via
36 commits and issues. These will be used in the assessment.

37 Some courses may have specific requirements about user story assignment. That is the case of EAPLI
38 in the second and third sprints (Table 3).


##### 1

2 Table 3 User stories per group member in EAPLI (sprint 2 and 3)

### 3 2.3 Professional and academic conduct

4 LEI's integraƟve projects are essenƟal components in the preparaƟon and training of students for their
5 future profession as soŌware engineers. A soŌware engineer assumes very important responsibiliƟes
6 today, where a large part of acƟviƟes are supported directly or indirectly by soŌware soluƟons that

```
Sprint US 1 2 3 4 5 6
2 US 221 Add a customer representative X
2 US 222 List customer representatives X
2 US 223 Edit a customer representative X
2 US 224 Disable a customer representative X
2 US 231 List public figures in Figure catalogue X
2 US 232 Search Figure catalogue X
2 US 233 Add Figure to the catalogue X
2 US 234 Decommission Figure X
2 US210 Authentication and authorization X
2 US211 Register users X
2 US212 Disable/enable users X
2 US213 List users X
2 US220 Register customer X
2 US230 Register Show request X
2 US235 List show requests of client X
2 US236 Edit a show request X
2 US240 Drone model creation X
2 US241 Add drone to the inventory X
2 US242 Remove drone from the inventory X
2 US243 List drones in the inventory X
2 US245 Add figure category X
2 US246 Edit figure category X
2 US247 List figure categories X
2 US248 Inactivate/Activate a figure category X
3 US 310 Create Show Proposal X
3 US 315 Add video of simulation to the proposal X
3 US 316 Send show proposal to the customer X
3 US 317 Mark show proposal as accepted X
3 US 318 Templates for show proposals X
3 US311 Add drones to a proposal X
3 US312 Add figures to a proposal X
3 US321 Add maintenance type X
3 US322 List maintenance types X
3 US323 Edit a maintenance type X
3 US325 List maintenance history of a drone X
3 US326 Add maintenance record to a drone X
3 US327 Register drone usage time X
3 US328 List drones needing preventive maintenance X
3 US340 DSL Plugin X
3 US341 Validate figure description X
3 US344 Generation of a drone program X
3 US345 Drone language Plugin X
3 US346 Validation of a drone program X
3 US370 Analyse a proposal X
3 US371 Accept/reject proposal X
3 US372 Check shows dates X
3 US373 Get show info X
```

```
1 are designed, implemented and maintained by soŌware engineers. In addiƟon to technical skills, the
2 soŌware engineers must follow one global set of principles that are part of the professional code of
3 ethics.
```
```
4 Students must know and apply principles of ethics and professional conduct. Below are some points
5 taken from the Code of Ethics and Deontology of the Portuguese Engineers AssociaƟon^1 :
```
6 • Engineers are aware of the implicaƟons of the integraƟon of technical systems in social,
7 economic and environmental context, which is why, in the development of new
8 technologies, they are concerned with criteria and values such as:
9 – the sustainability of the technical systems, throughout their life cycle;
10 – fitness for use and safety;
11 – the contribuƟon to the health and well-being of the ciƟzens;
12 – personal development contribuƟng to common good.
13 • The fundamental guideline in the creaƟon of new technological soluƟons will be to
14 maintain open the possibility of free and responsible acƟon, both to current and future
15 generaƟons.
16 • The engineer must oppose to the fraudulent or harmful use of its work.
17 • The engineer must seek the best technical soluƟons, considering the economic and quality
18 constraints.

19 The pracƟce of the principles of good conduct begins in the academic training process itself. Therefore,
20 principles such as accountability and integrity are of utmost importance. Academic integrity principles
21 published by MIT^2 can be considered general and applicable to our academic environment.

22 On this subject, it is also important that all students are aware of the Regulamento Disciplinar dos
23 Estudantes do InsƟtuto Politécnico do Porto^3.

### 24 2.4 Assessment

25 Each UC parƟcipaƟng in the project will carry out, at the end of each sprint, an individual and/or team
26 assessment (formaƟve and/or summaƟve) of the work carried out.

27 The criteria used in these assessments are defined exclusively by each UC, and they apply to the
28 technical aspects of the project that fit into the its programmaƟc objecƟves of each UC. As such, the
29 criteria applied vary and are disƟnct from one UC to another UC. The results (grades) obtained in a UC
30 do not directly influence the results of the others UC. It’s very important that the students apply a
31 suitable work methodology and divide the task taking the assessment in account. Failure to do so may
32 result in negaƟve consequences in the assessment of some UCs.

33 The assessment of each UC will be in accordance with the respecƟve Curricular Unit Form (FUC) and
34 may include other assessment moments. If these addiƟonal assessment moments exist, they will tend
35 to occur before the UC in quesƟon begins its parƟcipaƟon in the project or aŌer the end of the project
36 development (i.e. during the examinaƟon period).

37 LAPR4 assessment will be focused on the correct applicaƟon of the scrum methodology and of a
38 iteraƟve and incremental development process. TesƟng is an important component of this process.

(^1) hƩps://www.ordemengenheiros.pt/fotos/editor2/regulamentos/codigo_ed.pdf
(^2) hƩp://integrity.mit.edu
(^3) hƩps://www.ipp.pt/ensino/informacoes-
academicas/regulamentos/Despacho41032013_RegulamentoDisciplinarEstudantesIPP.pdf


## 1 3 System specificaƟons

```
2 Shodrone it’s a company dedicated to providing customized drone mulƟmedia shows. It has a library
3 of figures and allows clients to select sets of them for their personalized shows. It also allows clients
4 to submit proposals for new figures to be used in their super exclusive shows (e.g., a company may ask
5 for the drones to represent its logo in the sky). When submiƫng a figure, the client may decide
6 whether this will be exclusive - i.e. only available to that client – and if so, for how long would the
7 exclusivity period extend - or it the new figure would be available for all clients.
```
```
8 Shodrone may use dozens to hundreds of drones in a single show. Each figure has a script for each
9 drone involved, i.e. a program rouƟne run by the drone to implement that figure.
```
10 The soŌware to be developed aims at supporƟng most of Shodrone’s back office operaƟon:

11  Manage clients (register, update, etc.)
12  Manage clients’ requests (create, analysis and validaƟon, acceptance/rejecƟon, cancelling,
13 exclusivity, etc.). Pricing and billing are excluded.
14  Manage library of figures.

15 To avoid vendor lock-in, Shodrone wants to use a DSL (Domain Specific Language) to describe the
16 figures. The DSL code it’s not generated in the system, but in an outside specialized tool. The code is
17 then imported into the system and the generaƟon of each drone’s actual code is done using a specific
18 module/plugin.

19 Finaly, there is also the need to test/validate figures and complete shows:

20  SimulaƟon of the code of the figure, which means simulaƟon the operaƟon of all drones
21 involved and check if there are no collisions. A collision is when two drone are in the same
22 place at the same Ɵme. If you create a 3D matrix (e.g., 1 cell = 1 cubic meter) and use Ɵme-
23 based simulaƟon, it is possible to verify approximately that no collisions will occur.
24  Finally, there is also the need to test a full show, which is a composiƟon of mulƟple figures. In
25 this one, the simulaƟon involves the coordinaƟon with a central orchestrator/maestro server,
26 that gives the order to iniƟate a figure and receives feedback from each drone regarding the
27 compleƟon of a figure.

28 Shodrone thinks big and aims to become a leader in the drone air show business. One important
29 requirement is to support large, very large air shows. Hundreds of drones flying simultaneously. Thus,
30 the simulaƟon of a large number of drones may not be possible using just one machine. The system
31 should be scalable, so that the simulaƟon can be parallelized. A possibility is to divide the air space of
32 the show in several subareas and use a server for each subarea. The possibility of a drone moving from
33 a subarea to another must be addressed.

### 34 3.1 Use cases

35 The main use cases^4 agreed with the client are depicted in Figure 1 and Figure 2. Six main actors were
36 idenƟfied:

37 • Admin
38 • CRM Manager
39 • CRM Collaborator
40 • Show Designer
41 • Drone Tech

(^4) Other use cases might be necessary and added throughout the project implementaƟon. Missing use cases that
the team deems necessary must first be validated with the customer.


1 • Customer (Customer RepresentaƟve)

##### 2

3 Figure 1 Main use cases

4


##### 1

```
2 Figure 2 Main use cases (cont.)
```
#### 3 3.1.1 Users and roles

```
4 A user is someone with access to the system. It is idenƟfied by a unique valid email from Shodrone’s
5 domain (showdrone.com). A user also has a name and phone number. Users must authenƟcate into
6 the system to do anything.
```
```
7 At the moment, Shodrone’s management hasn’t yet decide if a user can have mulƟple roles in the
8 system. Right now, none has, but that may happen it the future. The number of roles is poised to rise
9 in the future.
```
#### 10 3.1.2 Customers

11 Shodrone works only in the European corporate and public markets. In the system, a customer has the
12 usual informaƟon for an enterprise, public enƟty, etc., including a unique European VAT number, an
13 address, etc.

14 A customer may have several representaƟves/employees interacƟng with the company, thus a list of
15 these representaƟves must be stored for each customer. Email (valid company email), name and
16 posiƟon will probably be enough for the purpose of the system. The set of acƟve representaƟves may
17 change over Ɵme.

18 A customer will also have status. A CRM collaborator can only submit show request of acƟve customers
19 and “VIP” customers have always priority over “Regular” customers. Only CRM Mangers can register
20 customers in the system and change their status (Deleted, Infringement, Created, Regular, VIP).

#### 21 3.1.3 Figures and shows

22 Shodrone is a leading provider of large drone shows. A show is a sequence of figures, and a figure is a
23 composiƟon of a large set of drones, each one running a specific rouƟne. In a staƟc figure, the drones
24 maintain their posiƟon in the air, while in a dynamic one they move in the air performing a rouƟne
25 with a fix duraƟon.

26 Shodrone has a strong commitment to conƟnuous improvement, thus it’s creaƟve department is
27 always designing new figures and updaƟng exisƟng ones. The current trend is “the bigger the beƩer”,
28 so shows are increasing the number of drones used. But Shodrone also receives specific requests from
29 customers, the most common being to display the logo of the client company in the sky.


```
1 Shodrone uses a special tool created in-house to design figures and shows and wants it to generate a
2 figure/show descripƟon in a high-level DSL. This neutral descripƟon should be used in order to avoid
3 vendor lock in and to be scalable, i.e. to allow its use with different number of drones. To be tested
4 and run, the actual code for each drone must be generated from the high-level descripƟon (given the
5 drone’s model and its role in the show).
```
6 The DSL descripƟon of a figure includes sets of geometric figures or 3D bitmaps, but not both in the
7 same figure, and movements applied on them. Currently, Shodrone only supports two types of
8 movements: rotaƟon on an axle and translaƟon. The DSL may evolve in the future to support more
9 advanced features. Each DSL version is idenƟfied by an ID. Shodrone believes, in the future, it will to
10 be able to automaƟcally migrate DSL code from previous versions.

11 Each element of a figure, i.e. a geometric figure or a 3D bitmap, is implemented using a drone type.
12 Please note that the same drone type may be used by more than one element. To generate the drones’
13 code for simulaƟng a figure, one has to supply the actual drone model for each drone type in the figure.
14 The same model can be supplied for all drone types, i.e. use a single drone model in the simulaƟon.
15 One must not forget that, currently, all figures in a show use the same drone set. No drone can be leŌ
16 out. The mapping of the drone types in the figure to drone models used in the simulaƟon is always a
17 surjecƟve funcƟon.

18 Nevertheless, not all drone models have the same capabiliƟes and an error will be generated if an
19 unsupported feature is used when generaƟng a drone’s code.

20 In the system, a figure has a code, a descripƟon, a version and, if it is an exclusive one, the client. The
21 figure designer should also be stored as well as the actual figure DSL code and DSL version. Please note
22 that different versions of the figure can be in use. A technical document describing the modelling of
23 figures and shows will be available.

24 The system must provide the tools to test/simulate figures and full shows.

#### 25 3.1.4 Show request

26 A customer contacts a Shodrone’s CRM Collaborator to submit a request for a show. The CRM
27 Collaborator creates the show request into the system. If it is a new customer, it must be created in
28 the system first.

29 A show request includes the customer, place, Ɵme, number of drones requested (tentaƟve) and
30 duraƟon. It also should include the show’s descripƟon, i.e. a document with the sequence of figures
31 from the Shodrone’s catalogue and/or request of new figures, as well as customer’s exclusivity
32 requirements. As usual, basic workflow informaƟon should also be kept (author of the request, history,
33 etc.)

34 Whenever new figures have to be created, the CRM Manager assigns each request to a Show Designer
35 that, based on the show request, designs the new figures and add them to the system. The CRM
36 Collaborator is then able to generate a show proposal with the figures the customer desires. If the
37 customer accepts the proposal, the CRM Collaborator updates the status of the request and the
38 proposal, and it goes into producƟon.

39 Upon acceptance of the show proposal by the customer, the show is scheduled by the CRM team. This
40 probably involves some negoƟaƟon with the customer. The date and Ɵme are stored in the system.


##### 1

```
2 Figure 3 Request and Proposal workflow
```
#### 3 3.1.5 Figure and show tesƟng

```
4 Shodrone has a strong commitment to quality and safety, thus all figures and shows must be simulated
5 and tested by the Tech department before being deployed. In order to test a show or a figure, a drone
6 technician has to generate actual code of the show/figure from the DSL code and deploy it on a tesƟng
7 environment. The actual drone programming language may be drone brand/type specific.
```
8 A show/figure must be tested in a 3D space, a rectangle prismaƟc volume divided in cubic volumes.
9 The dimensions of the volume must be the same for the whole show, as well as the size of the
10 elemental volume.

11 In a simulaƟon, the code of all drones involved is run “in parallel” to verify that there are no collisions.
12 An orchestrator is used to synchronize all drones. To ensure safety, two drones cannot be in the same
13 elemental volume at the same Ɵme. If this happens during a simulaƟon, it must be halted and the
14 collision reported so that the show/figure is redesigned.


## 1 4 User stories

### 2 4.1 Sprint 1

```
3 US101 Technical constraints
```
```
4 As Project Manager, I want the team to follow the technical constraints and concerns of the project.
5 These constraints and concerns are described in secƟon 5.
6 US102 Project repository
```
```
7 As Project Manager, I want the team to use the defined project repository in GitHub and setup a GitHub
8 tool for project management.
```
```
9 US103 Project structure
```
10 As Project Manager, I want the team to configure the project structure to facilitate/accelerate the
11 development of upcoming user stories.

12 Define the structure of the project to support the envisioned architecture, such as presented in Figure
13 4, including support for adopted technologies (e.g., ANTLR)

14 US104 ConƟnuous integraƟon server

15 As Project Manager, I want the team to setup a conƟnuous integraƟon server.

16 GitHub AcƟons/Workflows should be used

17 US105 Automated deployment

18 As Project Manager, I want the team to add to the project the necessary scripts, so that
19 build/execuƟons/deployments... can be executed effortlessly.

20 Include scripts for all the major tasks and execuƟon of applicaƟons

21 US110 Domain model

22 As Project Manager, I want the team to elaborate a Domain Model using DDD.

### 23 4.2 Sprint 2

##### 24

##### 25

26 Figure 4 System components in sprint 2

27


```
1 US210 AuthenƟcaƟon and authorizaƟon^5
2 As a Project Manager, I want the system to support and apply authenƟcaƟon and authorizaƟon for all
3 its users and funcƟonaliƟes.
```
```
4 US211 Register users
5 As Administrator, I want to be able to register users of the backoffice.
```
```
6 This must also be achieved by a bootstrap process.
7 US212 Disable/enable users
8 As Administrator, I want to be able to disable/enable users of the backoffice.
```
```
9 US213 List users
```
10 As Administrator, I want to be able to list the users of the backoffice, including their status.

11 US220 Register customer

12 As a CRM Collaborator, I want to register a customer, and that the system automaƟcally creates a
13 customer representaƟve for that customer.

14 This must also be achieved by a bootstrap process. The customer representaƟve will also be a user of
15 the system (Customer App).

16 US 221 Add a customer representaƟve

17 As a CRM Collaborator, I want to register a new representaƟve of a customer.

18 The customer representaƟve will also be a user of the system (restricted to the Customer App), thus
19 each representaƟve will be a disƟnct system user. There is no need to verify that customer
20 representaƟve’s email in the customer’s domain. Actually this could be extremely difficult or even
21 impossible, and many users have emails outside the company’s domain.

22 US 222 List customer representaƟves

23 As a CRM Collaborator, I want to list all customer representaƟves of a given customer. It should not list
24 disabled representaƟves.

25 US 223 Edit a customer representaƟve

26 As a CRM Collaborator, I want to edit the informaƟon (email and phone number) of a customer
27 representaƟve. All other informaƟon cannot be changed.

28 US 224 Disable a customer representaƟve

29 As a CRM Collaborator, I want to disable a customer representaƟve so that they are not contacted in
30 the future.

31 US230 Show request

32 As a CRM Collaborator, I want to register (create) a show request.

33 US 231 Figure catalogue

34 As CRM Collaborator, I want to list all acƟve public figures in the catalogue so that I can select them
35 during the design of a show request proposal.

(^5) You may, and are advise to, use exisƟng frameworks to handle these authenƟcaƟon and user management
aspects. They are a necessity but are not the main business focus of the system. The team should work primarily
on use cases that have meaningful business value.


```
1 US 232 Search Figure catalogue
2 As CRM Collaborator, I want to search the figure catalogue by category and/or keyword.
3 The search should ignore accents and shouldn’t be case sensiƟve.
```
```
4 US 233 Add Figure to the catalogue
5 As Show designer I want to add a figure to the public catalogue.
```
```
6 Figures are classified with a category and a set of keywords. If a figure is custom-made to a customer’s
7 request it is not public and can only be used in shows for that customer.
8 US 234 Decommission Figure
```
9 As CRM Manager, I want to decommission a figure from the catalogue so that it will not be used
10 anymore.

11 US 235 List show requests of client

12 As CRM Manager or CRM Collaborator, I want to list all show requests of a client.

13 The show request status informaƟon should be provided.

14 US 236 Edit show requests

15 As CRM Collaborator, I want to edit a show requests of a client.

16 Only show requests without a proposal can be edited.

17 US240 Drone model creaƟon

18 As a Drone Tech, I want to create a drone model in the system.

19 This must also be achieved by a bootstrap process. A drone model includes its behaviour under wind
20 as a tolerance of the drone’s posiƟon (x, y, z) as a funcƟon of the wind speed (x, y, z). In a first crude
21 approach, this can be done in steps. Here is an example in a given direcƟon (wind in m/s):

22 - wind <= 5 -> 0,
23 - 5 < wind <= 7 -> 0.3 m,
24 - 7 < wind <= 10 -> 0.5 m,
25 - 10 < wind <= 15, 0.8 m,
26 - 15 < wind – not safe to fly.

27 US241 Add drone to the inventory

28 As a Drone Tech, I want to add drones of an exisƟng type to inventory. For each drone the serial number
29 has to be stored.

30 This must also be achieved by a bootstrap process.

31 US242 Remove drone from the inventory

32 As a Drone Tech, I want to remove a specific drone from the inventory. The reason for removal and the
33 date must be stored.

34 US243 List drones in the inventory

35 As a Drone Tech, I want to list acƟve drones of a given model in the inventory.

36 US245 Add figure category

37 As a Show Designer, I want to add a figure category to the figure category catalogue.

38 The category name must be unique (not case sensiƟve).


```
1 US246 Edit figure category
2 As a Show Designer, I want to edit an exisƟng figure category in the figure category catalogue.
3 US247 List figure categories
```
```
4 As a Show Designer or as a CRM Collaborator, I want to list all figure categories in the catalogue.
5 The category status informaƟon should be provided.
```
```
6 US248 InacƟvate/AcƟvate a figure category
7 As a Show Designer, I want to inacƟvate/acƟvate an exisƟng figure category in the figure category
8 catalogue.
```
```
9 InacƟvated categories cannot be used in new figures.
```
10 US251 SpecificaƟon of the language for figure and show descripƟon

11 As a PO, I want a high-level neutral language to describe figures to be specified.

12 This language will have to support the requirements in secƟon 3.1.3.

13 US253 ConfiguraƟon of a drone’s language

14 As a Drone Tech, I want to specify in the system the programming language for a given drone model,
15 so that drones of this model can be used in figures/shows.

16 A given programming language can be supported by several drone models.

17 US255 ConfiguraƟon of proposal templates

18 As a CRM manager, I want to define a language to specify proposal templates.

19 US261 IniƟate simulaƟon for a figure

20 As a system user, I want to start a simulaƟon process for a figure so that I can check for collisions before
21 approving it.

22 Acceptance criteria:

23 • This component must be implemented in C and must uƟlize processes, pipes, and signals.
24 • The system should fork a new process for each drone in the figure
25 • Each drone process should execute its designated movement script.
26 • Pipes should facilitate communicaƟon between the main process and each drone process.
27 • The main process should track drone posiƟons over Ɵme using an appropriate data
28 structure.

29 US262 Capture and process drone movements

30 As a simulaƟon process, I want to receive movement commands from drone scripts so that I can track
31 drone posiƟons over Ɵme.

32 Acceptance criteria:

33 • Each drone process must send posiƟon updates to the main process via a pipe.
34 • The main process should maintain a Ɵme-indexed 3D matrix to track drone posiƟons.
35 • The system must store past posiƟons to anƟcipate and detect potenƟal collisions.

36 US263 Detect drone collisions in real Ɵme

37 As a simulaƟon system, I want to conƟnuously monitor drone posiƟons for overlaps so that I can
38 idenƟfy and report collisions.


1 Acceptance criteria:
2 • The system must detect when two or more drones occupy the same posiƟon at the same
3 Ɵme.
4 • Upon detecƟng a collision, the system should log the event and noƟfy the involved drones
5 via signals.
6 • Each drone must handle the received signal and noƟfy the system user with a message.
7 • When a drone receives a SIGUSR1 (collision detected), it should block other signals while
8 handling it.
9 • The system should allow early terminaƟon if collisions exceed a predefined threshold by
10 sending terminaƟon signals to drones.

11 US264 Synchronize drone execuƟon with a Ɵme step

12 As a simulaƟon engine, I want to synchronize drone movements based on Ɵme steps So that I can
13 accurately simulate real-world execuƟon.

14 Acceptance criteria:

15 • The simulaƟon must progress step by step.
16 • Each drone process should send posiƟon updates at defined intervals.
17 • The main process must ensure all updates for a given Ɵme step are processed before
18 advancing to the next step.

19 US265 Generate a simulaƟon report

20 As a system user, I want to receive a summary of the simulaƟon results so that I can determine if the
21 figure is safe to use.

22 Acceptance criteria:

23 • The system must generate a report and store it in a file.
24 • The report should include the total number of drones and their execuƟon status.
25 • If collisions occur, the report must list Ɵmestamps and posiƟons.
26 • The report should indicate whether the figure passed or failed validaƟon.

27 US266 Generate a simulaƟon report

28 As a simulaƟon engine, I want to incorporate environmental factors such as wind into the drone
29 simulaƟon so that the drones’ flight paths become more realisƟc and adapt to dynamic condiƟons.

30 Acceptance criteria:

31 • The main process must load environmental configuraƟon data (e.g., wind speed/direcƟon)
32 from an external file at simulaƟon start.
33 • Each drone process receives periodic updates about current environmental condiƟons via
34 pipes.
35 • Drone movement scripts are adapted to factor in environmental influences, modifying
36 their paths accordingly.
37 • The collision detecƟon mechanism is enhanced to consider deviaƟons in drone trajectories
38 caused by environmental factors.

### 39 4.3 Sprint 3

40 One scenario for the system components in sprint 3 is depicted in Figure 5.


##### 1

```
2 Figure 5 System components in sprint 3
```
```
3
```
```
4 US 310 Create Show Proposal
5 As CRM Collaborator I want to start the process for creaƟng a show proposal so that we can reply to
6 the customer.
7 The show proposal includes the total number of drones to be used in the show. Currently, all figures
8 in a show must use all drones.
9 The show proposal must follow a predefined template.
```
10 US311 Add drones to a proposal

11 As a CRM Collaborator, I want to configure the list of drone models (number of drones and model) of
12 a show proposal.

13 The drones in the proposal must be compaƟble with the drones in the Shodrone’s inventory. There is
14 no need to verify if these drones are used in another show on the same date.

15 US312 Add figures to a proposal

16 As a CRM Collaborator, I want to add one of the available figures to a show proposal.

17 Any acƟve figure can be added to the show proposal. A figure may have more than one occurrence in
18 a show, but never in two consecuƟve posiƟons.

19 For each figure, it must be established the relaƟon between each drone type in the figure and the
20 drone models in the show.

21 US 315 Add video of simulaƟon to the proposal

22 As CRM Collaborator, I want to add a video^6 of the simulated show so the customer can have a preview
23 of the show.

24 US 316 Send show proposal to the customer

25 As CRM Collaborator, I want to send the show proposal to the customer.

26 The proposal to be sent is a properly formaƩed document with the show details and a link to the video
27 preview. The format of the proposal must be one supported by the system and has to be generated
28 using the correct plugin.

(^6) In the scope of LAPR4, the team does not need to actually generate the video and can use any suitable video
file.


```
1 US 317 Mark show proposal as accepted
2 As CRM Collaborator, I want to mark the proposal as accepted by the customer by aƩaching the
3 customer’s acceptance email.
```
```
4 US 318 Templates for show proposals
5 As CRM Manager, I want to be able to configure the template that formats the document to be sent to
6 the customer. The plugin used to validate the proposal template must be previously registered in the
7 system.
8 US321 Add maintenance type
```
```
9 As a Drone Tech, I want to add a maintenance type.
```
10 The maintenance types apply to all drone models.

11 US322 List maintenance types

12 As a Drone Tech, I want to list all maintenance types in the system.

13 US323 Edit a maintenance type

14 As a Drone Tech, I want to edit an exisƟng maintenance type.

15 Only maintenance types without stored maintenance records can be edited.

16 US325 List maintenance history of a drone

17 As a Drone Tech, I want to list a drone’s maintenance history between two dates.

18 US326 Add maintenance record to a drone

19 As a Drone Tech, I want to add a maintenance record to a given drone.

20 A maintenance record is of an exisƟng maintenance type. Some maintenance operaƟons reset the
21 usage Ɵme counter of the drone.

22 US327 Register drone usage Ɵme

23 As a Drone Tech, I want to record the flying/usage Ɵme of a given drone.

24 US328 List drones needing prevenƟve maintenance

25 As a Drone Tech, I want to list all drones requiring prevenƟve maintenance in a given date.

26 A drone is said to require prevenƟve maintenance when its usage exceeds the maintenance threshold
27 defined for that model.

28 US340 DSL Plugin

29 As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse the figure
30 high-level descripƟon.

31 US341 Validate figure descripƟon

32 As a Show Designer, I want to validate the syntax of the figure descripƟon (DSL), so that I can register
33 the figure in the system.

34 US344 GeneraƟon of a drone program

35 As a Drone Tech, I want the system to use the figure/show high-level descripƟon code to generate the
36 code of the drones to be used in the simulaƟon/test.

37 US345 Drone language Plugin

38 As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse/validate
39 a drone program. There must be a plugin for each different drone language.


```
1 US346 ValidaƟon of a drone program
2 As a Drone Tech, I want to validate the syntax of the code for a specific drone in a given show/figure,
3 so that I can later test the figure/show.
```
```
4 US347 Proposal generaƟon
5 As CRM Manager, I want the system to validate the proposal template and to generate the proposal
6 document for the show proposal.
7 US348 Show generaƟon
8 As a Drone Tech, I want the system to generate the show high-level descripƟon from its set of figures,
9 so that I can later generate the actual code for each drone.
```
10 US361 IniƟalize hybrid simulaƟon environment with shared memory

11 As a Drone Tech, I want to start the simulaƟon with a mulƟ-threaded parent process and mulƟple child
12 drone processes communicaƟng through a shared memory area, so that the system efficiently
13 coordinates simulaƟon data across processes.

14 Acceptance criteria:

15 • The parent process spawns dedicated threads for its funcƟonaliƟes.
16 • Each drone is launched as an independent process.
17 • A shared memory segment is allocated and properly iniƟalized for inter-process
18 communicaƟon.
19 • Drone processes are configured to use semaphores for synchronizaƟon.
20 • This component must be implemented in C and must uƟlize threads, mutexes, condiƟon
21 variables, and signals.

22 US362 Implement funcƟon-specific threads in the parent process

23 As a PO, I want the simulaƟon controller parent process to have at least two dedicated threads (one
24 for collision detecƟon and one for report generaƟon), so that each funcƟonality operates concurrently
25 and independently.

26 Acceptance criteria:

27 • The parent process creates a collision detecƟon thread responsible for scanning the
28 shared memory for drone posiƟon conflicts.
29 • The parent process creates a collision detecƟon thread responsible for scanning the
30 shared memory for drone posiƟon conflicts.
31 • A report generaƟon thread is created to compile simulaƟon results and respond to
32 collision events.
33 • Any addiƟonal thread that you deem appropriate for any of the required funcƟonaliƟes.
34 • Threads are managed using mutexes and condiƟon variables for internal synchronizaƟon.

35 US363 NoƟfy report thread via condiƟon variables upon collision

36 As a PO, I want the simulaƟon system collision detecƟon thread to noƟfy the report generaƟon thread
37 through condiƟon variables when a collision occurs, so that the report is updated in real Ɵme with
38 accurate collision informaƟon.

39 Acceptance criteria:

40 • The collision detecƟon thread monitors the shared memory for overlapping drone posiƟons.

41 • Upon detecƟng a collision, the thread signals the report generaƟon thread using condiƟon variables.

42 • The report generaƟon thread, waiƟng on the condiƟon variable, immediately processes the collision
43 event and logs it.


```
1 • Proper mutex locking is used to ensure thread-safe noƟficaƟon.
2 US364 Enforce step-by-step simulaƟon synchronizaƟon
3 As a PO, I want the simulaƟon engine to synchronize the simulaƟon's step-by-step progression using
4 semaphores, so that all drone processes and parent threads advance in lockstep through each
5 simulaƟon Ɵme step.
```
```
6 Acceptance criteria:
7 • Semaphores are used to control the progression of each simulaƟon Ɵme step.
8 US365 Generate and store final simulaƟon report
```
9 As a Drone tech, I want a comprehensive report that details the simulaƟon outcomes — including
10 drone execuƟon statuses, collision events (with Ɵmestamps and posiƟons), and overall validaƟon
11 results —, so that I can assess the safety and performance of the figure post-simulaƟon.

12 Acceptance criteria:

13  The report generaƟon thread aggregates data from the shared memory once the simulaƟon
14 concludes.
15  The report includes the total number of drones, individual execuƟon statuses, and detailed
16 collision events.
17  The final validaƟon result (pass/fail) is clearly indicated.
18  The complete report is saved to a file for future reference.

19 US366 Integrate environmental influences into simulaƟon

20 As a PO, I want the simulaƟon to incorporate environmental factors such as wind into the drone
21 simulaƟon, so that the drones’ flight paths become more realisƟc and adapt to dynamic condiƟons.

22 Acceptance criteria:

23  The parent process spawns an addiƟonal “environment” thread at simulaƟon start
24  This thread loads environmental configuraƟon (wind speed/direcƟon) from a file
25  Environment data is wriƩen into the shared memory segment at each Ɵme step
26  The collision-detecƟon thread factors in possible driŌ caused by wind when scanning for
27 overlapping posiƟons

28 US370 Analyse a proposal

29 As a Customer, I want to have access to a show proposal of mine. I received a link/code.

30 US371 Accept/reject proposal

31 As a Customer, I want to accept/reject a proposal. I may provide feedback.

32 US372 Check shows dates

33 As a Customer, I want to list my scheduled shows.

34 US373 Get show info

35 As a Customer, I want to get the details of a show (scheduled or in the past), including the drone
36 models, figures, duraƟon, etc.

37 US376 Show tesƟng

38 As a Drone Tech, I want to select a show to be tested in the Show Simulator, among any of those
39 available at the Backoffice Server.


1 US378 Running test

2 As a Drone Tech, I want to connect a Remote Drone running at a remote network node to the Show
3 Simulator.


## 1 5 Non-FuncƟonal Requirements (NFR)

```
2 This secƟon presents some specific non-funcƟonal requirements. This includes some constraints and
3 concerns that should be considered when designing and implemenƟng the soluƟon.
4 NFR01 - Project management using scrum
5 Scrum should be used for project management. The group’s LAPR4 PL teacher will be the Scrum Master
6 and there will be one weekly scrum meeƟng with the scrum Master during the LAPR4 PL+OT class.
7 The Development Process document, available at Moodle^7 , provides detailed informaƟon regarding
8 this requirement.
9 NFR02 - Technical DocumentaƟon
```
10 Project documentaƟon should be always available on the project repository ("docs" folder, markdown
11 format) and, when applicable, in accordance to the UML notaƟon. The development process of every
12 US (e.g.: analysis, design, tesƟng, etc.) must be reported (as part of the documentaƟon). Whenever
13 possible, the PlantUML tool shall be used to generate diagrams. The diagrams’ source files and the
14 actual diagrams in a vector format (PNG) must be included in the repository.

15 NFR03 - Test-driven development

16 The team should aim to adopt a test-driven development approach.

17 NFR04 - Source Control

18 The source code of the soluƟon as well as all the documentaƟon and related arƟfacts should be
19 versioned in a GitHub repository to be provided to the students. Only the main (master/main) branch
20 will be used (e.g., as a source for releases)

21 NFR05 - ConƟnuous IntegraƟon

22 The Github repository will provide night builds with publishing of results and metrics.

23 NFR06 - Deployment and Scripts

24 The repository should include the necessary scripts to build and deploy the soluƟon in a variety of
25 systems (at least Linux and Windows). It should also include a readme.md file in the root folder
26 explaining how to build, deploy and execute the soluƟon.

27 NFR07 - Database by configuraƟon

28 The system must support that data persistence is done either "in memory" or in a relaƟonal database
29 (RDBMS). Although in-memory database soluƟons can be used during development and tesƟng, the
30 soluƟon must include a final deployment where a remote persistent relaƟonal database is used. The
31 system should have the ability to iniƟalize some default data.

32 NFR08 - AuthenƟcaƟon and AuthorizaƟon

33 The system must support and apply authenƟcaƟon and authorizaƟon for all its users and
34 funcƟonaliƟes.

35 NFR09 - Programming language

36 The soluƟon should be implemented using Java as the main language. Other languages can be used in
37 accordance with more specific requirements.

(^7) hƩps://moodle.isep.ipp.pt/mod/resource/view.php?id=258685


```
1 NFR10 – Network sockets APIs
2 The network sockets APIs may either implement a new applicaƟon protocol developed for this purpose
3 or use an exisƟng standard applicaƟon protocol, like HTTP.
```
4 NFR11 – High-level language (DSL) and drones’ language analysis/validaƟon
5 The support for this funcƟonality must follow specific technical requirements provided in LPROG. The
6 ANTLR tool should be used (hƩps://www.antlr.org/).
7 NFR12 – SimulaƟon system in sprint 3
8 Shodrone wants the simulaƟon system to use a mulƟthreaded parent process and child drone
9 processes communicaƟng via shared memory, with funcƟonaliƟes separated into dedicated threads
10 (collision detecƟon and report generaƟon), so that the simulaƟon runs step-by-step with robust
11 synchronizaƟon using semaphores and can be terminated via signals when a collision threshold is
12 exceeded.


