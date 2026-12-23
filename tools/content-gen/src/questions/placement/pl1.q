// Placement form A — 52 questions (L 26 + R 26), about a quarter of each Part of the real test. PLACEMENT usage: never shown in practice,
// dictation or other tests. Difficulty is spread 1-5 inside every Part for the Rasch estimate.

// Part 1 — 2 photographs
@pl1_p1_04 p=1 d=2 t=retail u=PLACEMENT img=pl1_p1_04.jpg
img: A woman wearing a white hat is sitting behind an outdoor table at a small market stall. Woven baskets and colorful bags are displayed on the table in front of a brick wall.
? _ | listening.photo_state | wrong_action
* Some baskets have been placed on a table.
- The woman is putting on a hat.
- A table is being carried outside.
- Some bags are hanging from a tree.
= Giỏ đã được bày trên bàn. Cô ấy đang đội mũ (wearing), không phải đang đội vào (putting on).
~ stall, woven

@pl1_p1_05 p=1 d=4 t=shipping u=PLACEMENT img=pl1_p1_05.jpg
img: Two large metal shipping containers, one gray and one beige, stand side by side on a paved lot. Bare trees and a fence are behind them. No people are visible.
? _ | listening.photo_state | person_absent
* Two containers are standing next to each other.
- Some containers have been stacked on top of each other.
- A container is being lifted by a crane.
- Workers are painting a container.
= Hai công-te-nơ đặt cạnh nhau, không chồng lên nhau, không có cần cẩu hay người.
~ container, side by side

// Part 2 — 6 question-response
@pl1_p2_01 p=2 d=1 t=office u=PLACEMENT
> M US: Where is the printer paper?
? _ | listening.wh_question | wrong_wh
* In the cabinet by the door.
- About two hundred pages.
- Yes, I printed it.
= Hỏi Where → cần nơi chốn.

@pl1_p2_03 p=2 d=2 t=travel u=PLACEMENT
> M CA: Who's picking up the clients at the airport?
? _ | listening.wh_question | similar_sound
* Ms. Lopez offered to do it.
- Their flight was comfortable.
- I'll pick a different color.
= Hỏi Who → cần người. "pick a different color" lặp âm "pick" nhưng sai nghĩa.

@pl1_p2_04 p=2 d=3 t=office u=PLACEMENT
> W US: Why was the budget meeting postponed?
? _ | listening.wh_question | repeated_word
* Because the director is out sick today.
- The budget looks good this year.
- In the large meeting room.
= Hỏi Why → cần lý do. Hai câu kia lặp từ "budget", "meeting".

@pl1_p2_05 p=2 d=3 t=retail u=PLACEMENT
> M US: Should we order the new shelves online or buy them at the store?
? _ | listening.choice |
* Online is usually cheaper.
- Yes, we should.
- They're on the top shelf.
= Câu hỏi lựa chọn A hay B → không trả lời Yes/No.

@pl1_p2_06 p=2 d=4 t=hr u=PLACEMENT
> W UK: Haven't you finished the training course yet?
? _ | listening.negative_question |
* I still have two modules left.
- The train leaves at noon.
- The course was held downtown.
= Câu hỏi phủ định "chưa xong à?" → "còn hai phần" là trả lời gián tiếp hợp lý.

@pl1_p2_07 p=2 d=5 t=office u=PLACEMENT
> M CA: The quarterly report is due on Friday, isn't it?
? _ | listening.tag_question | indirect
* Didn't you get the e-mail about the extension?
- It was a very long quarter.
- I'll report to the front desk.
= Trả lời bằng một câu hỏi ngược: hạn đã được gia hạn (có e-mail báo) → câu trả lời gián tiếp.

// Part 3 — 3 conversations
@pl1_p3_01 p=3 d=2 t=dining u=PLACEMENT
> W US: Hi, I'd like to reserve a table for six people on Saturday evening, around seven.
> M US: Let me check. I'm sorry, we're fully booked at seven, but I can offer you eight thirty.
> W US: That's a bit late. Do you have anything earlier?
> M US: We have a table at six. It's next to the window, too.
> W US: Perfect. I'll take that one.
? Why is the woman calling? | listening.purpose |
* To make a reservation
- To change an order
- To complain about a meal
- To ask about a job
= "I'd like to reserve a table for six people".
? What problem does the man mention? | listening.problem |
* A time is not available.
- The restaurant is closing early.
- A window table is broken.
- The menu has changed.
= "we're fully booked at seven".
? What time will the woman most likely arrive? | listening.detail | d=3
* At six o'clock
- At seven o'clock
- At seven thirty
- At eight thirty
= Cô ấy nhận bàn lúc sáu giờ ("I'll take that one").
~ reserve, fully booked

@pl1_p3_02 p=3 d=3 t=office u=PLACEMENT
> M CA: Sandra, the new laptops for the sales team were delivered this morning.
> W UK: Great. Have they been set up yet?
> M CA: Not yet. The IT department is short-staffed this week, so they can't install the software until Thursday.
> W UK: Hmm, the sales team is traveling to the trade show on Wednesday. Could you ask IT if one of their staff could come in early tomorrow?
> M CA: Sure, I'll call them right away.
? What was delivered this morning? | listening.detail | d=2
* Some computers
- Some furniture
- Some brochures
- Some phones
= "the new laptops ... were delivered".
? Why is there a delay? | listening.reason |
* A department does not have enough staff.
- Some software has not arrived.
- A delivery was sent to the wrong office.
- The sales team is on vacation.
= "The IT department is short-staffed this week".
? What will the man do next? | listening.next_action | d=4
* Contact another department
- Drive to a trade show
- Install some software himself
- Reschedule a team trip
= "I'll call them right away" — gọi cho phòng IT.
~ short-staffed, trade show

@pl1_p3_03 p=3 d=4 t=marketing u=PLACEMENT
> W US: Ken, I just looked at the results of our customer survey. Most people like our new cereal, but a lot of them said the box is hard to open.
> M US: That's useful. Should we bring this to the packaging supplier?
> W US: I'd rather we test a few designs ourselves first. If we go to them with a clear request, it'll save time.
> M US: Makes sense. I'll ask the design team to prepare some samples by next week.
? What are the speakers discussing? | listening.main_idea | d=3
* Feedback about a product
- A new advertising campaign
- The cost of some ingredients
- A delay in production
= Kết quả khảo sát khách hàng về sản phẩm ngũ cốc mới.
? What does the woman imply about the supplier? | listening.implied_meaning | d=5
* They should be given specific instructions.
- They have raised their prices.
- They made a serious mistake.
- They are difficult to contact.
= "If we go to them with a clear request, it'll save time" → nên đưa yêu cầu cụ thể cho nhà cung cấp.
? What will the man ask the design team to do? | listening.request |
* Create some sample packages
- Conduct another survey
- Visit a supplier's factory
- Change a product's flavor
= "prepare some samples by next week".
~ survey, packaging, supplier

// Part 4 — 3 talks (the last one with a graphic)
@pl1_p4_01 p=4 d=3 t=travel u=PLACEMENT
> W UK: Good morning, and welcome aboard this city tour. My name is Grace, and I'll be your guide today. We'll begin at the old harbor, where you'll have thirty minutes to take photos. After that, we'll drive to the history museum. Please note that the museum doesn't allow food or drinks inside, so you may want to finish your snacks on the bus. Lunch will be served at noon at a seafood restaurant near the park.
? Who most likely is the speaker? | listening.speaker_identity | d=2
* A tour guide
- A museum director
- A bus mechanic
- A restaurant owner
= "I'll be your guide today".
? What does the speaker remind listeners about? | listening.detail |
* A rule at the museum
- The price of lunch
- A change in the schedule
- Where to buy tickets
= Bảo tàng không cho mang đồ ăn, thức uống vào.
? Where will lunch be served? | listening.detail | d=4
* Near a park
- At the old harbor
- Inside the museum
- On the bus
= "a seafood restaurant near the park".
~ harbor, welcome aboard

@pl1_p4_02 p=4 d=4 t=finance u=PLACEMENT
> M US: Hi, this is Raymond Cho from Westfield Bank, returning your call about the business loan. I've reviewed the documents you sent, and everything looks fine except for one thing: we need financial statements from the last two years, not just this year. Once those arrive, I can send your application to our review committee, which meets every Tuesday. If you have questions, my direct line is 555-0142.
? Why is the speaker calling? | listening.purpose | d=3
* To follow up on a loan application
- To open a new bank account
- To report a payment error
- To schedule a job interview
= "returning your call about the business loan" → hồ sơ vay vốn.
? What does the speaker need? | listening.request |
* Additional financial records
- A signed contract
- A new phone number
- A copy of an ID card
= Cần báo cáo tài chính của hai năm gần nhất, không chỉ năm nay.
? What will happen after the documents arrive? | listening.next_action | d=5
* The application will be forwarded to a committee.
- The loan will be approved immediately.
- The listener will be invited to a meeting.
- A fee will be charged to the account.
= "I can send your application to our review committee".
~ loan, financial statement, committee

@pl1_p4_03 p=4 d=5 t=events u=PLACEMENT
g: Riverside Food Festival — Saturday
g| Time | Stage Event
g| 11:00 | Cooking demonstration
g| 12:30 | Children's baking class
g| 2:00 | Local band
g| 4:00 | Chef competition
> M AU: Welcome to the Riverside Food Festival. Before you explore, a quick change to today's schedule. The local band is stuck in traffic, so they'll swap places with the event that was planned for right after them. Everything else stays the same. Also, remember that all food stalls accept cards, so there's no need to look for a cash machine.
? Where is the announcement being made? | listening.location | d=3
* At a festival
- At a restaurant
- At a cooking school
- At a concert hall
= Lễ hội ẩm thực.
? Look at the graphic. When will the band perform? | listening.graphic | d=5
* At 4:00
- At 11:00
- At 12:30
- At 2:00
= Ban nhạc đổi chỗ với sự kiện ngay sau họ (4:00).
? What does the speaker say about the food stalls? | listening.detail | d=4
* They accept card payments.
- They close at four o'clock.
- They are next to the stage.
- They sell local products only.
= Các quầy nhận thẻ.
~ swap, stall

// Part 5 — 8 incomplete sentences
@pl1_p5_01 p=5 d=1 t=office u=PLACEMENT
? Ms. Chen ___ in the accounting department for five years. | grammar.verb_tense |
* has worked
- working
- work
- to work
= "for five years" → hiện tại hoàn thành "has worked".

@pl1_p5_03 p=5 d=2 t=hr u=PLACEMENT
? All new employees must attend a ___ session on their first day. | grammar.word_form |
* training
- trained
- trains
- trainer
= Danh từ ghép "training session" (buổi đào tạo).

@pl1_p5_05 p=5 d=3 t=manufacturing u=PLACEMENT
? The factory's new machines are ___ faster than the old ones. | grammar.comparison |
* much
- very
- most
- more
= Bổ nghĩa cho so sánh hơn "faster" dùng "much"; không dùng "very" trước so sánh hơn.

@pl1_p5_07 p=5 d=3 t=marketing u=PLACEMENT
? The marketing team decided ___ the product launch until the spring. | grammar.gerund_infinitive |
* to postpone
- postponing
- postponed
- postpone
= "decide + to V".

@pl1_p5_08 p=5 d=4 t=finance u=PLACEMENT
? ___ sales increased last quarter, the company's profits remained flat. | grammar.adverb_clause |
* Although
- Because
- Despite
- Unless
= Hai vế tương phản (doanh số tăng nhưng lợi nhuận không đổi) + mệnh đề → "Although". "Despite" cần danh từ.

@pl1_p5_10 p=5 d=4 t=facilities u=PLACEMENT
? The elevator in the east wing is currently ___ repair. | grammar.prep_collocation |
* under
- below
- among
- within
= Cụm cố định "under repair" (đang được sửa chữa).

@pl1_p5_11 p=5 d=5 t=hr u=PLACEMENT
? Had the director known about the delay, she ___ the client sooner. | grammar.inversion |
* would have informed
- will inform
- has informed
- would inform
= Đảo ngữ điều kiện loại 3 "Had + S + V3" → "would have + V3".

@pl1_p5_12 p=5 d=5 t=finance u=PLACEMENT
? The board insisted that the proposal ___ reviewed by an outside auditor. | grammar.subjunctive |
* be
- is
- was
- being
= "insist that + S + (should) V nguyên thể" → giả định "be reviewed".

// Part 6 — 1 text (4 blanks, one sentence insertion)
@pl1_p6_01 p=6 d=3 t=housing u=PLACEMENT
# notice | Notice to Residents | Maple Court Apartments
Dear Residents,

The water supply to Building B will be shut off on Tuesday, June 3, from 9 A.M. to 1 P.M. while workers [[1]] the main pipes. We recommend storing some water in advance.

[[2]] Residents who need assistance during this time may contact the management office.

We understand that this may be [[3]]. [[4]], the new pipes will greatly improve water pressure throughout the building.

Thank you for your understanding.
Maple Court Management
? _ | grammar.verb_tense | d=2
* replace
- replaced
- will have replaced
- replacing
= Mệnh đề thời gian "while workers ___" nói về tương lai → dùng hiện tại đơn "replace".
? _ | reading.sentence_insertion | d=4
* The elevators in Building B will continue to operate as usual.
- The swimming pool will open for the summer season next week.
- Rent payments can now be made through our online portal.
- We are pleased to welcome several new residents this month.
= Đoạn nói về việc cắt nước tòa B → câu chèn về những gì vẫn hoạt động ở tòa B là liền mạch.
? _ | vocab.adjective | d=3
* inconvenient
- inconvenience
- inconveniently
- inconveniences
= Sau "be" cần tính từ → "inconvenient".
? _ | grammar.connector | d=4
* However
- Therefore
- For example
- Similarly
= Câu trước: bất tiện; câu sau: lợi ích lâu dài → tương phản "However".
~ shut off, water pressure

// Part 7 — 3 single passages (2/3/4 questions) + 1 multiple-passage set (5 questions)
@pl1_p7_01 p=7 d=2 t=events u=PLACEMENT
# advertisement | Advertisement
Riverside Community Center
Summer Cooking Classes

Learn to make simple, healthy meals in just six weeks! Classes meet every Wednesday from 6 to 8 P.M., starting July 2. All ingredients are provided. The fee is $90 for the full course. Space is limited to twelve students, so sign up early at the front desk or on our Web site.
? What is being advertised? | reading.main_idea |
* A series of classes
- A new restaurant
- A cooking competition
- A job opening
= Khóa học nấu ăn 6 tuần.
? What is included in the fee? | reading.detail | d=3
* Ingredients
- Kitchen tools to take home
- A cookbook
- Transportation
= "All ingredients are provided".
~ ingredient, sign up

@pl1_p7_02 p=7 d=3 t=office u=PLACEMENT
# email | To: All Staff | From: Paula Grant | Date: March 10 | Subject: Office move
Hello everyone,

As you know, our team is moving to the fifth floor next month. To prepare, please pack the items on your desk into the boxes provided by Friday, March 28. Label each box with your name and new desk number, which you can find on the floor plan attached to this e-mail.

Movers will transfer the boxes over the weekend, and your computers will be set up by the IT department before Monday morning. If you have large personal items, such as plants or lamps, please take them home or move them yourself.

Thank you,
Paula Grant
Office Manager
? What is the purpose of the e-mail? | reading.purpose | d=2
* To give instructions for a move
- To announce a new office manager
- To invite staff to a meeting
- To request new computers
= Hướng dẫn chuẩn bị chuyển văn phòng.
? What is attached to the e-mail? | reading.detail |
* A floor plan
- A list of movers
- A moving schedule
- A box label
= "the floor plan attached to this e-mail".
? What are employees asked to do with large personal items? | reading.request | d=4
* Take care of them on their own
- Leave them on their desks
- Give them to the IT department
- Put them in labeled boxes
= "please take them home or move them yourself".
~ label, floor plan, transfer

@pl1_p7_03 p=7 d=4 t=hr u=PLACEMENT
# article | Business News — Local
HARLOW (April 8) — Brightline Logistics announced on Monday that it will open a new distribution center in Harlow this autumn. —[1]— The center, located on Route 9, is expected to create about 300 jobs.

Company spokesperson Mina Okafor said that Harlow was chosen because of its location near two major highways. —[2]— "Our customers want faster delivery, and this site lets us reach the entire region within a day," she explained.

Hiring will begin in June. —[3]— Brightline will hold a job fair at the Harlow Public Library on June 14, where applicants can meet managers and apply on the spot. —[4]—
? What is the article mainly about? | reading.main_idea | d=3
* A company's expansion
- A new highway project
- A change in delivery prices
- A library event
= Công ty mở trung tâm phân phối mới ở Harlow.
? Why did Brightline choose Harlow? | reading.reason |
* It is close to major roads.
- It has low building costs.
- Its library is very large.
- Many customers live there.
= "because of its location near two major highways".
? What will happen on June 14? | reading.detail |
* People can apply for jobs.
- A distribution center will open.
- A highway will be completed.
- A spokesperson will retire.
= Hội chợ việc làm: ứng viên gặp quản lý và nộp đơn tại chỗ.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Positions include warehouse workers, drivers, and office staff." | reading.sentence_insertion | d=5
* [3]
- [1]
- [2]
- [4]
= Sau "Hiring will begin in June" nói về các vị trí tuyển dụng là liền mạch nhất.
~ distribution center, job fair, on the spot

@pl1_p7_04 p=7 d=5 t=travel u=PLACEMENT
# web_page | Web page
Greenway Car Rental — Weekend Rates (Friday noon to Monday noon)
• Compact car (4 seats): $95
• Midsize car (5 seats): $120
• SUV (5 seats): $160
• Minivan (7 seats): $185
Child seats: $10 per seat. Drivers must be at least 21 years old.
# email | To: reservations@greenwayrental.com | From: Ines Moreau | Date: April 2 | Subject: Weekend booking
Hello,

I would like to rent a vehicle for the weekend of April 18. There will be six of us, including my two young children, so I will also need two child seats.

My husband and I will share the driving. Could you also tell me whether the car can be returned at your airport office instead of downtown?

Ines Moreau
? What is indicated about the rental rates? | reading.detail | d=3
* They cover a three-day period.
- They include insurance.
- They are lower on Sundays.
- They apply to drivers under 21.
= Từ trưa thứ Sáu đến trưa thứ Hai.
? Which vehicle will Ms. Moreau most likely rent? | reading.cross_reference | d=4
* The minivan
- The compact car
- The midsize car
- The SUV
= Sáu người → minivan 7 chỗ.
? How much will Ms. Moreau pay in total, before tax? | reading.cross_reference | d=5
* $205
- $185
- $195
- $180
= 185 + 2 × 10 = 205.
? What does Ms. Moreau ask about? | reading.request | d=3
* Returning the car at a different location
- Adding a third driver
- Picking up the car early
- Paying by bank transfer
= Trả xe ở văn phòng sân bay.
? In the e-mail, the word "share" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4
* take turns at
- divide the cost of
- tell others about
- own together
= "share the driving" → thay phiên lái.
~ minivan, child seat
