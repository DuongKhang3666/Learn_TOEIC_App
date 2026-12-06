// Placement form E — 50 questions (L 25 + R 25). PLACEMENT usage: never shown in practice,
// dictation or other tests. Difficulty is spread 1-5 inside every Part for the Rasch estimate.

// Part 1 — 3 photographs
@pl5_p1_01 p=1 d=1 t=retail u=PLACEMENT
img: A man is paying for groceries with a credit card at a checkout counter.
? _ | listening.photo_action |
* He's paying at a counter.
- He's stocking some shelves.
- He's pushing a cart outside.
- He's weighing some fruit.
= Anh ấy thanh toán tại quầy.
~ checkout, counter

@pl5_p1_02 p=1 d=3 t=outdoors u=PLACEMENT
img: Several umbrellas are open over the tables of an outdoor café. No customers are seated.
? _ | listening.photo_state | person_absent
* Some umbrellas are shading the tables.
- Customers are eating outdoors.
- A waiter is closing an umbrella.
- Tables are being carried inside.
= Ô che bàn, không có khách.
~ shade, outdoor café

@pl5_p1_03 p=1 d=5 t=construction u=PLACEMENT
img: Stacks of bricks are piled on wooden pallets next to a partly built wall. A wheelbarrow is parked beside them.
? _ | listening.photo_state | related_object
* Some bricks have been stacked on pallets.
- A worker is pushing a wheelbarrow.
- A wall is being knocked down.
- Some pallets are being loaded onto a truck.
= Không có người; gạch đã được chất trên pallet.
~ pallet, pile

// Part 2 — 7 question-response
@pl5_p2_01 p=2 d=1 t=office u=PLACEMENT
> W CA: Who's in charge of the new project?
? _ | listening.wh_question | wrong_wh
* Mr. Tanaka is.
- Next month.
- It's very interesting.
= Hỏi Who.

@pl5_p2_02 p=2 d=2 t=transportation u=PLACEMENT
> M UK: How often does the shuttle bus run?
? _ | listening.wh_question | wrong_wh
* Every fifteen minutes.
- From the hotel lobby.
- It's free.
= Hỏi How often.

@pl5_p2_03 p=2 d=2 t=dining u=PLACEMENT
> W US: Would you like your coffee with milk or sugar?
? _ | listening.choice |
* Just milk, thanks.
- Yes, it's hot.
- In a large cup.
= Chọn một.

@pl5_p2_04 p=2 d=3 t=events u=PLACEMENT
> M AU: The caterer hasn't confirmed the lunch order.
? _ | listening.statement |
* I'll give them a call.
- It was a delicious lunch.
- About twenty people.
= Phản hồi bằng hành động.

@pl5_p2_05 p=2 d=3 t=finance u=PLACEMENT
> W UK: Didn't you send the invoice to the client?
? _ | listening.negative_question |
* Yes, this morning.
- It's a large client.
- I'll pay with cash.
= Xác nhận đã gửi.

@pl5_p2_06 p=2 d=4 t=hr u=PLACEMENT
> M CA: When will the new warehouse manager start working here?
? _ | listening.wh_question | indirect
* We're still interviewing candidates.
- In the sales department.
- She's very experienced.
= Gián tiếp: chưa tuyển xong.

@pl5_p2_07 p=2 d=5 t=office u=PLACEMENT
> W AU: Is the report ready to be printed?
? _ | listening.yes_no | indirect
* I'm waiting for the final numbers.
- The printer is new.
- It was ready yesterday at the shop.
= Gián tiếp: chưa.

// Part 3 — 3 conversations
@pl5_p3_01 p=3 d=2 t=dining u=PLACEMENT
> M CA: Hi, I'd like to make a reservation for dinner tonight for four people.
> W US: Certainly. What time would you like?
> M CA: Around seven thirty, please.
> W US: I'm sorry, we're fully booked then. We have a table at eight fifteen.
> M CA: That's fine. I'll take it.
? Why is the man calling? | listening.purpose | d=1
* To book a table
- To order takeout
- To cancel a reservation
- To ask about a job
= Đặt bàn.
? What problem does the woman mention? | listening.problem |
* A time is not available.
- The restaurant is closed.
- The menu has changed.
- The table is too small.
= Kín chỗ lúc 7:30.
? What time will the man arrive? | listening.detail | d=3
* At 8:15
- At 7:30
- At 7:00
- At 8:30
= 8:15.

@pl5_p3_02 p=3 d=3 t=technology u=PLACEMENT
> W AU: Kevin, my computer keeps freezing when I open the sales database.
> M UK: Several people have reported the same problem. It started after last night's update.
> W AU: I need to finish a report by noon.
> M UK: You can use the laptop in the meeting room. It hasn't been updated yet.
? What problem does the woman have? | listening.problem | d=2
* Her computer keeps freezing.
- She lost her password.
- Her printer is broken.
- She cannot find a file.
= Máy bị treo.
? What caused the problem? | listening.reason |
* A software update
- A power outage
- A virus
- A broken cable
= Bản cập nhật tối qua.
? What does the man suggest? | listening.suggestion | d=4
* Using another computer
- Restarting her computer
- Calling the manufacturer
- Asking for more time
= Dùng laptop phòng họp.

@pl5_p3_03 p=3 d=4 t=events u=PLACEMENT
g: Workshop Schedule — Saturday
g| Time | Workshop
g| 9:00 | Public Speaking
g| 11:00 | Time Management
g| 1:00 | Project Planning
g| 3:00 | Team Leadership
> M US: Hi, Anna. Are you going to any workshops on Saturday?
> W CA: Yes, but I have a dentist appointment in the morning until eleven thirty.
> M US: Then you'll miss the first two. Which one are you interested in?
> W CA: The one right after lunch. I've been asked to lead a new project next month.
? What does the woman have in the morning? | listening.detail | d=2
* A dental appointment
- A meeting
- A flight
- A class
= Hẹn nha sĩ.
? Look at the graphic. Which workshop will the woman most likely attend? | listening.graphic | d=5
* Project Planning
- Public Speaking
- Time Management
- Team Leadership
= Ngay sau bữa trưa 1:00.
? Why is the woman interested in the workshop? | listening.reason | d=4
* She will lead a project soon.
- Her manager requires it.
- She wants a promotion.
- She is changing jobs.
= Sắp dẫn dắt dự án mới.

// Part 4 — 2 talks
@pl5_p4_01 p=4 d=3 t=travel u=PLACEMENT
> W US: Good afternoon, passengers. This is your captain speaking. We'll be landing in Seattle in about twenty-five minutes, a little earlier than scheduled. The weather in Seattle is cloudy, with a temperature of fourteen degrees. Our flight attendants will now pass through the cabin to collect any trash.
? Who is the speaker? | listening.speaker | d=2
* A pilot
- A flight attendant
- A tour guide
- A travel agent
= Cơ trưởng.
? What does the speaker say about the arrival? | listening.detail |
* It will be early.
- It will be delayed.
- It will be at a different airport.
- It will be bumpy.
= Sớm hơn dự kiến.
? What will flight attendants do now? | listening.next_action | d=4
* Collect trash
- Serve meals
- Check seat belts
- Hand out forms
= Thu gom rác.

@pl5_p4_02 p=4 d=4 t=finance u=PLACEMENT
> M UK: Hello, Ms. Rivera. This is Daniel from Pinewood Bank. I'm calling about your application for a small business loan. We've reviewed your documents, and we need one more item: your business plan for the next two years. Once we receive it, we can make a decision within a week. You can upload it through our secure website.
? Why is the speaker calling? | listening.purpose | d=3
* To request a document
- To approve a loan
- To offer a credit card
- To report a problem with an account
= Xin thêm tài liệu.
? What does the speaker need? | listening.request | d=4
* A business plan
- A tax return
- A bank statement
- An ID card
= Kế hoạch kinh doanh.
? How should Ms. Rivera send the document? | listening.detail | d=5
* Through a website
- By mail
- In person
- By fax
= Tải lên website.

// Part 5 — 12 incomplete sentences
@pl5_p5_01 p=5 d=1 t=office u=PLACEMENT
? Please send the report to ___ by Friday. | grammar.pronoun |
* me
- my
- I
- mine
= Tân ngữ.

@pl5_p5_02 p=5 d=1 t=retail u=PLACEMENT
? The new shop on Main Street sells ___ shoes and bags. | grammar.conjunction |
* both
- either
- neither
- whether
= "both … and".

@pl5_p5_03 p=5 d=2 t=travel u=PLACEMENT
? The flight was delayed ___ bad weather. | grammar.preposition |
* because of
- because
- so that
- although
= Cụm danh từ.

@pl5_p5_04 p=5 d=2 t=hr u=PLACEMENT
? All employees are required ___ the safety training. | grammar.infinitive |
* to complete
- completing
- complete
- completed
= "be required to V".

@pl5_p5_05 p=5 d=3 t=finance u=PLACEMENT
? The company reported a ___ increase in profits this year. | vocab.adjective |
* substantial
- substantially
- substance
- substantiate
= Tính từ trước danh từ.

@pl5_p5_06 p=5 d=3 t=events u=PLACEMENT
? The festival will take place ___ the weather is good. | grammar.conjunction |
* as long as
- in spite of
- because of
- instead of
= "as long as" = miễn là.

@pl5_p5_07 p=5 d=3 t=technology u=PLACEMENT
? Our technicians will ___ the new system next week. | vocab.verb |
* install
- instill
- insist
- inspire
= Cài đặt.

@pl5_p5_08 p=5 d=4 t=marketing u=PLACEMENT
? The campaign was so successful ___ the company extended it for another month. | grammar.conjunction |
* that
- which
- as
- then
= "so … that".

@pl5_p5_09 p=5 d=4 t=office u=PLACEMENT
? Ms. Patel has been working here ___ more than ten years. | grammar.preposition |
* for
- since
- during
- while
= "for + khoảng thời gian".

@pl5_p5_10 p=5 d=4 t=manufacturing u=PLACEMENT
? The defective parts ___ to the supplier last week. | grammar.passive |
* were returned
- returned
- have returning
- return
= Bị động quá khứ.

@pl5_p5_11 p=5 d=5 t=hr u=PLACEMENT
? Seldom ___ so many qualified applicants for a single position. | grammar.inversion |
* have we received
- we have received
- received we
- we received
= Đảo ngữ sau "Seldom".

@pl5_p5_12 p=5 d=5 t=finance u=PLACEMENT
? The merger is expected to proceed ___ final approval from regulators. | grammar.preposition |
* pending
- during
- despite
- toward
= "pending" = trong khi chờ.

// Part 6 — 1 passage
@pl5_p6_01 p=6 d=3 t=events u=PLACEMENT
# email | To: All Members | From: Riverside Book Club | Subject: Next meeting
Dear Members,

Our next meeting will be held on Thursday, March 20, at 7 P.M. in the library's community room. We will [[1]] the novel "The Silent River" by Helen Moore.

[[2]] Refreshments will be provided by our volunteer committee.

If you are unable to attend, please let us know [[3]] Tuesday so that we can plan accordingly.

We look forward to [[4]] you there.
? _ | vocab.verb | d=2
* discuss
- discussion
- discussing
- discussed
= "will + V".
? _ | reading.sentence_insertion | d=4
* Please finish reading the book before the meeting.
- The library will be closed that day.
- Membership fees have increased.
- Our club has been canceled.
= Câu dặn dò phù hợp.
? _ | grammar.preposition | d=3
* by
- in
- until
- at
= "by + hạn chót".
? _ | grammar.gerund | d=4
* seeing
- see
- saw
- seen
= "look forward to + V-ing".

// Part 7 — 3 passages (2 + 3 + 4)
@pl5_p7_01 p=7 d=2 t=facilities u=PLACEMENT
# notice | Notice
Elevator Out of Service

The east elevator will be out of service on Monday, April 7, from 8 A.M. to 12 P.M. for repairs. Please use the west elevator or the stairs. We apologize for the inconvenience.
? What is the purpose of the notice? | reading.purpose | d=1
* To announce elevator repairs
- To introduce a new elevator
- To warn about stairs
- To explain a fire drill
= Sửa thang máy.
? How long will the work last? | reading.detail | d=3
* Four hours
- Two hours
- All day
- One week
= 8 giờ đến 12 giờ.

@pl5_p7_02 p=7 d=3 t=retail u=PLACEMENT
# review | Product Review
Breeze Air Purifier ★★★★☆
Reviewed by Tom Walsh

I bought this air purifier for my bedroom, and I've noticed a big difference in air quality. It's very quiet, so it doesn't disturb my sleep. The only downside is that the replacement filters are expensive. Overall, I'm happy with it and would recommend it.
? Where does Mr. Walsh use the product? | reading.detail | d=2
* In his bedroom
- In his office
- In his car
- In his kitchen
= Phòng ngủ.
? What does Mr. Walsh like about the product? | reading.detail |
* It is quiet.
- It is cheap.
- It is small.
- It has a timer.
= Rất êm.
? What problem does Mr. Walsh mention? | reading.problem | d=4
* Filters cost a lot.
- It is noisy.
- It is hard to clean.
- It stopped working.
= Lõi lọc thay thế đắt.

@pl5_p7_03 p=7 d=4 t=office u=PLACEMENT
# email | To: All Staff | From: Laura Chen | Date: October 2 | Subject: New expense system
Dear colleagues,

Beginning November 1, all expense reports must be submitted through our new online system, ExpenseNow. — [1] — Paper forms will no longer be accepted.

Training sessions will be held on October 15 and 22 in Conference Room B. — [2] — Each session will last about one hour.

Employees who travel frequently are especially encouraged to attend. — [3] — If you cannot attend either session, a recorded version will be available on the intranet. — [4] —

Laura Chen
Finance Manager
? What is the purpose of the e-mail? | reading.purpose | d=3
* To announce a new system
- To request travel reports
- To schedule a meeting
- To introduce a new manager
= Hệ thống báo cáo chi phí mới.
? What will happen after November 1? | reading.detail |
* Paper forms will not be accepted.
- Training sessions will start.
- Travel will be reduced.
- Expense limits will increase.
= Không nhận form giấy.
? What is indicated about employees who cannot attend training? | reading.inference |
* They can watch a recording.
- They must attend later.
- They cannot use the system.
- They must contact Ms. Chen.
= Có bản ghi trên intranet.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Please register for one of them on the HR portal." | reading.sentence_insertion | d=5
* [2]
- [1]
- [3]
- [4]
= Sau câu về các buổi đào tạo.
