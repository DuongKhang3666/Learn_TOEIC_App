// Placement form F — 50 questions (L 25 + R 25). PLACEMENT usage: never shown in practice,
// dictation or other tests. Difficulty is spread 1-5 inside every Part for the Rasch estimate.

// Part 1 — 3 photographs
@pl6_p1_01 p=1 d=1 t=office u=PLACEMENT
img: A woman is putting papers into a folder at her desk.
? _ | listening.photo_action |
* She's organizing some papers.
- She's throwing away a folder.
- She's printing a document.
- She's cleaning a window.
= Cô ấy sắp xếp giấy tờ vào tập.
~ folder, organize

@pl6_p1_02 p=1 d=3 t=transportation u=PLACEMENT
img: Motorcycles are parked in a row along a narrow street. Shops line the street, but no one is visible.
? _ | listening.photo_state | person_absent
* Some motorcycles are parked side by side.
- Riders are putting on helmets.
- A street is being repaired.
- Motorcycles are moving through traffic.
= Xe máy đỗ thành hàng, không ai.
~ side by side, narrow

@pl6_p1_03 p=1 d=5 t=retail u=PLACEMENT
img: Shelves of books reach up to the ceiling in a bookstore. A rolling ladder is attached to one of the shelves.
? _ | listening.photo_state | related_object
* A ladder has been attached to some shelves.
- A clerk is climbing a ladder.
- Books are being unpacked from boxes.
- Some shelves are being assembled.
= Thang trượt gắn vào kệ, không ai đang leo.
~ rolling ladder, ceiling

// Part 2 — 7 question-response
@pl6_p2_01 p=2 d=1 t=dining u=PLACEMENT
> M AU: What time does the restaurant open for dinner?
? _ | listening.wh_question | wrong_wh
* At five thirty.
- Near the theater.
- A table for two.
= Hỏi giờ.

@pl6_p2_02 p=2 d=2 t=office u=PLACEMENT
> W UK: Where should I put these boxes of paper?
? _ | listening.wh_question | wrong_wh
* In the storage room, please.
- Ten boxes.
- They arrived today.
= Hỏi Where.

@pl6_p2_03 p=2 d=2 t=retail u=PLACEMENT
> M US: Do you sell phone chargers here?
? _ | listening.yes_no |
* Yes, in aisle three.
- I'll call you later.
- The phone is new.
= Yes + vị trí.

@pl6_p2_04 p=2 d=3 t=hr u=PLACEMENT
> W CA: Why was the Friday negotiation workshop called off?
? _ | listening.wh_question | wrong_wh
* The trainer missed her flight.
- In Room 12.
- About three hours.
= Hỏi Why.

@pl6_p2_05 p=2 d=3 t=events u=PLACEMENT
> M UK: Let's ask the hotel for a larger conference room.
? _ | listening.suggestion |
* Good idea, more people signed up.
- The hotel is downtown.
- It was a large conference.
= Đồng ý.

@pl6_p2_06 p=2 d=4 t=finance u=PLACEMENT
> W US: How much will the new software cost?
? _ | listening.wh_question | indirect
* We're still comparing prices.
- It's easy to use.
- Next Tuesday.
= Gián tiếp: chưa biết.

@pl6_p2_07 p=2 d=5 t=office u=PLACEMENT
> M CA: Weren't you supposed to meet the client today?
? _ | listening.negative_question | indirect
* She postponed until next week.
- The client is from Tokyo.
- I met him at the station.
= Đính chính: khách dời lịch.

// Part 3 — 3 conversations
@pl6_p3_01 p=3 d=2 t=retail u=PLACEMENT
> W US: Hi, I bought this lamp here last week, but it doesn't turn on.
> M AU: I'm sorry. Do you have your receipt?
> W US: Yes, here it is.
> M AU: Thanks. We can exchange it for a new one, or give you a full refund.
> W US: I'll take a new one, please.
? What problem does the woman report? | listening.problem | d=1
* A lamp does not work.
- A lamp is the wrong color.
- She was overcharged.
- An item is missing.
= Đèn không bật.
? What does the man ask for? | listening.request |
* A receipt
- An ID card
- A phone number
- A credit card
= Biên lai.
? What does the woman decide to do? | listening.next_action | d=3
* Exchange the item
- Get a refund
- Repair the lamp
- Buy a different lamp
= Đổi đèn mới.

@pl6_p3_02 p=3 d=3 t=office u=PLACEMENT
> M UK: Hi, Rachel. Do you know if the training room is available on Thursday afternoon?
> W CA: I think the sales team booked it for a workshop.
> M UK: Oh, I wanted to use it for the new employee orientation.
> W CA: Why don't you check the conference room on the third floor? It's usually free on Thursdays.
? What does the man want to do? | listening.main_idea | d=2
* Use a room for an event
- Attend a workshop
- Join the sales team
- Meet a new employee
= Dùng phòng cho buổi định hướng.
? Who has booked the training room? | listening.detail |
* The sales team
- The HR team
- A client
- New employees
= Nhóm bán hàng.
? What does the woman suggest? | listening.suggestion | d=4
* Checking another room
- Changing the date
- Asking the sales team
- Holding the event online
= Xem phòng họp tầng ba.

@pl6_p3_03 p=3 d=4 t=finance u=PLACEMENT
g: Monthly Expenses — Marketing Dept.
g| Category | Amount
g| Advertising | $8,500
g| Travel | $3,200
g| Software | $1,100
g| Events | $4,700
> W AU: Thomas, I've been reviewing last month's expenses for our department.
> M US: Is anything unusual?
> W AU: Yes. The second highest category was much more than usual because of the trade show in Chicago.
> M US: That makes sense. Let's include that in the report so the director understands.
? What is the woman reviewing? | listening.main_idea | d=2
* Department expenses
- A trade show schedule
- A marketing plan
- Software options
= Chi phí phòng.
? Look at the graphic. Which category does the woman say was higher than usual? | listening.graphic | d=5
* Events
- Advertising
- Travel
- Software
= Cao thứ hai là Events ($4,700).
? What does the man suggest? | listening.suggestion | d=4
* Explaining the cost in a report
- Reducing advertising
- Canceling a trade show
- Calling the director now
= Ghi vào báo cáo.

// Part 4 — 2 talks
@pl6_p4_01 p=4 d=3 t=events u=PLACEMENT
> M CA: Welcome to the Oakwood Art Museum. Today's guided tour will last about one hour. We'll begin with our collection of modern paintings on the first floor, then move to the sculpture garden. Please note that photography is not permitted inside the galleries. At the end of the tour, you'll receive a ten percent discount coupon for our gift shop.
? Where is the talk taking place? | listening.location | d=2
* At a museum
- At a school
- At a garden center
- At a gift shop
= Bảo tàng nghệ thuật.
? What are listeners NOT allowed to do? | listening.detail |
* Take photos in the galleries
- Visit the garden
- Buy souvenirs
- Ask questions
= Không chụp ảnh.
? What will listeners receive at the end? | listening.detail | d=4
* A discount coupon
- A free poster
- A guidebook
- A drink
= Phiếu giảm 10%.

@pl6_p4_02 p=4 d=4 t=manufacturing u=PLACEMENT
> W UK: Good morning, team. I have an important update. Starting next Monday, we'll be switching to a new packaging material made from recycled paper. This will reduce our plastic use by about forty percent. The new material handles a little differently, so we'll hold a short training session on Friday at two P.M. Attendance is required for everyone on the packing line.
? What is the speaker mainly discussing? | listening.main_idea | d=3
* A change in packaging
- A new product line
- A safety problem
- A schedule change
= Đổi vật liệu đóng gói.
? What benefit does the speaker mention? | listening.detail | d=4
* Less plastic will be used.
- Costs will be lower.
- Packing will be faster.
- Products will be lighter.
= Giảm 40% nhựa.
? What are packing line workers required to do? | listening.request | d=5
* Attend a training session
- Work overtime on Monday
- Order new materials
- Fill out a survey
= Dự buổi đào tạo thứ Sáu.

// Part 5 — 12 incomplete sentences
@pl6_p5_01 p=5 d=1 t=dining u=PLACEMENT
? The café is located ___ the bank and the post office. | grammar.preposition |
* between
- among
- through
- beside
= "between … and".

@pl6_p5_02 p=5 d=1 t=office u=PLACEMENT
? Mr. Grant ___ his e-mail every morning. | grammar.subject_verb |
* checks
- check
- checking
- are checked
= Chủ ngữ số ít.

@pl6_p5_03 p=5 d=2 t=retail u=PLACEMENT
? The store offers a ___ discount to students. | vocab.adjective |
* special
- specially
- specialize
- specialty
= Tính từ.

@pl6_p5_04 p=5 d=2 t=travel u=PLACEMENT
? Visitors should arrive ___ to avoid long lines. | vocab.adverb |
* early
- earliest
- earlier than
- earliness
= Trạng từ "early".

@pl6_p5_05 p=5 d=3 t=hr u=PLACEMENT
? The training program is designed for employees ___ want to improve their skills. | grammar.relative_clause |
* who
- which
- whose
- what
= Chủ ngữ chỉ người.

@pl6_p5_06 p=5 d=3 t=finance u=PLACEMENT
? The company will ___ its prices next month due to rising costs. | vocab.verb |
* raise
- rise
- arise
- rose
= Ngoại động từ "raise".

@pl6_p5_07 p=5 d=3 t=technology u=PLACEMENT
? Please make sure the files are saved ___ before closing the program. | vocab.adverb |
* properly
- proper
- property
- propriety
= Trạng từ.

@pl6_p5_08 p=5 d=4 t=events u=PLACEMENT
? Tickets for the concert sold out ___ two hours. | grammar.preposition |
* within
- among
- along
- above
= "within + thời gian".

@pl6_p5_09 p=5 d=4 t=marketing u=PLACEMENT
? The marketing team is ___ new ways to reach younger customers. | vocab.verb |
* exploring
- expiring
- exporting
- expecting
= Tìm kiếm cách mới.

@pl6_p5_10 p=5 d=4 t=office u=PLACEMENT
? If I ___ more time, I would help you with the report. | grammar.conditional |
* had
- have
- will have
- having
= Điều kiện loại 2.

@pl6_p5_11 p=5 d=5 t=manufacturing u=PLACEMENT
? Only after the inspection was completed ___ the machines restarted. | grammar.inversion |
* were
- they were
- did
- was it
= Đảo ngữ sau "Only after".

@pl6_p5_12 p=5 d=5 t=hr u=PLACEMENT
? The director recommended that the policy ___ immediately. | grammar.subjunctive |
* be revised
- is revised
- was revised
- revising
= Giả định.

// Part 6 — 1 passage
@pl6_p6_01 p=6 d=3 t=travel u=PLACEMENT
# letter | To: Mr. James Holt | From: Grand Harbor Hotel | Subject: Your reservation
Dear Mr. Holt,

Thank you for choosing the Grand Harbor Hotel. We are pleased to [[1]] your reservation for a deluxe room from June 10 to June 13.

[[2]] Check-in begins at 3 P.M., and check-out is at 11 A.M.

Please note that our outdoor pool will be closed for maintenance during your stay. [[3]], guests may use the indoor pool and fitness center free of charge.

We look forward to [[4]] you.
? _ | vocab.verb | d=2
* confirm
- confirmation
- confirming
- confirmed
= "to + V".
? _ | reading.sentence_insertion | d=4
* Breakfast is included in your room rate.
- Your reservation has been canceled.
- The hotel is fully booked.
- Rooms are not available in June.
= Thông tin bổ sung phù hợp.
? _ | grammar.connector | d=4
* However
- Therefore
- For example
- Similarly
= Tương phản: hồ ngoài trời đóng nhưng có hồ trong nhà.
? _ | grammar.gerund | d=3
* welcoming
- welcome
- welcomed
- welcomes
= "look forward to + V-ing".

// Part 7 — 3 passages (2 + 3 + 4)
@pl6_p7_01 p=7 d=2 t=events u=PLACEMENT
# advertisement | Advertisement
Spring Plant Sale

The Greenfield Garden Club will hold its annual plant sale on Saturday, April 19, from 9 A.M. to 3 P.M. at the community center. Flowers, herbs, and vegetable plants will be available. All proceeds support local school gardens.
? What is being advertised? | reading.main_idea | d=1
* A plant sale
- A cooking class
- A school event
- A garden tour
= Bán cây.
? What will the money be used for? | reading.detail | d=3
* School gardens
- A new community center
- Club travel
- Park repairs
= Vườn trường học.

@pl6_p7_02 p=7 d=3 t=office u=PLACEMENT
# text_message | Text message chain
Nina Lopez [10:15 A.M.]: Hi Mark, the client meeting has been moved from 2 P.M. to 4 P.M.
Mark Evans [10:17 A.M.]: OK. I have a dentist appointment at 3:30, though.
Nina Lopez [10:18 A.M.]: Can you reschedule it?
Mark Evans [10:20 A.M.]: I'll try. If not, could you lead the meeting?
Nina Lopez [10:21 A.M.]: Sure, just send me your notes.
? What change has been made? | reading.detail | d=2
* A meeting time has been changed.
- A meeting has been canceled.
- A client has been replaced.
- A room has been changed.
= Đổi giờ họp.
? Why might Mr. Evans miss the meeting? | reading.reason |
* He has a medical appointment.
- He will be traveling.
- He has another meeting.
- He is sick.
= Hẹn nha sĩ 3:30.
? What does Ms. Lopez ask Mr. Evans to do? | reading.request | d=4
* Send her his notes
- Call the client
- Cancel his appointment
- Book a room
= Gửi ghi chú.

@pl6_p7_03 p=7 d=4 t=technology u=PLACEMENT
# article | Business News — Local
Tech Startup Opens New Office

Brightwave, a software company that makes scheduling apps for small businesses, has opened a new office in Riverside. — [1] — The office will be home to about 60 employees, including engineers and customer support staff.

The company chose Riverside because of its growing technology community and lower office rents. — [2] — Brightwave's CEO, Maria Santos, said the company plans to double its workforce over the next three years.

The company is currently hiring for several positions. — [3] — A job fair will be held at the new office on May 5. — [4] —
? What is the article mainly about? | reading.main_idea | d=3
* A company's new office
- A new scheduling app
- A local job shortage
- A change in leadership
= Văn phòng mới.
? Why did Brightwave choose Riverside? | reading.reason |
* Lower rents
- Government support
- A large airport
- The CEO lives there
= Tiền thuê thấp và cộng đồng công nghệ.
? What does the company plan to do? | reading.detail |
* Hire more employees
- Open another office abroad
- Release a new product
- Move its headquarters
= Tăng gấp đôi nhân sự.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Applicants are encouraged to bring copies of their résumés." | reading.sentence_insertion | d=5
* [4]
- [1]
- [2]
- [3]
= Sau câu về hội chợ việc làm.
