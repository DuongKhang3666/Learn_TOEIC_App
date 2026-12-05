// Placement form B — 50 questions (L 25 + R 25), same blueprint as form A. PLACEMENT usage.

// Part 1 — 3 photographs
@pl2_p1_01 p=1 d=1 t=dining u=PLACEMENT
img: A waiter is pouring water into a glass for a woman sitting at a restaurant table.
? _ | listening.photo_action |
* A waiter is filling a glass.
- A waiter is clearing a table.
- A woman is reading a menu.
- A woman is paying a bill.
= Người phục vụ đang rót nước vào ly.
~ pour, fill

@pl2_p1_02 p=1 d=2 t=transportation u=PLACEMENT
img: Several cars are parked in a row along a quiet street lined with trees. Nobody is in the picture.
? _ | listening.photo_state | person_absent
* Some vehicles are parked along a street.
- Some drivers are getting out of their cars.
- Some trees are being cut down.
- A street is being repaved.
= Không có người → loại hành động. Xe "are parked" là trạng thái.
~ vehicle, lined with

@pl2_p1_03 p=1 d=3 t=office u=PLACEMENT
img: Two women are standing at a whiteboard. One is pointing at a chart while the other is taking notes on a tablet.
? _ | listening.photo_action | related_object
* One of the women is gesturing toward a chart.
- One of the women is erasing a whiteboard.
- They're hanging a chart on a wall.
- They're plugging in a tablet.
= Một người đang chỉ vào biểu đồ ("gesturing toward a chart"). Không ai xóa bảng hay treo biểu đồ.
~ gesture, whiteboard

// Part 2 — 7 question-response
@pl2_p2_01 p=2 d=1 t=office u=PLACEMENT
> W US: When will the new manager start?
? _ | listening.wh_question | wrong_wh
* Next Monday, I believe.
- In the sales department.
- She's very experienced.
= Hỏi When → cần thời gian.

@pl2_p2_02 p=2 d=1 t=retail u=PLACEMENT
> M UK: How much is this jacket?
? _ | listening.wh_question |
* It's on sale for forty dollars.
- It's made of wool.
- Yes, it's a nice color.
= Hỏi How much → cần giá tiền.

@pl2_p2_03 p=2 d=2 t=office u=PLACEMENT
> W CA: Would you mind watering the plants while I'm away?
? _ | listening.request |
* Not at all. How often do they need it?
- The water bottle is in the fridge.
- I'll be away for a week, too.
= Lời nhờ "Would you mind...?" → "Not at all" = sẵn lòng. Hai câu kia lặp từ "water", "away".

@pl2_p2_04 p=2 d=3 t=travel u=PLACEMENT
> M US: Which hotel did you stay at in Boston?
? _ | listening.wh_question | repeated_word
* The one across from the convention center.
- I stayed for three nights.
- Boston is a beautiful city.
= Hỏi Which hotel → cần chỉ ra khách sạn nào. Hai câu kia lặp "stayed", "Boston".

@pl2_p2_05 p=2 d=3 t=hr u=PLACEMENT
> W UK: Is the job interview in person or by video?
? _ | listening.choice |
* They said it would be online.
- Yes, the interview went well.
- I'll see you in person.
= Câu hỏi lựa chọn → chọn một phương án ("online" = qua video).

@pl2_p2_06 p=2 d=4 t=finance u=PLACEMENT
> M CA: Why don't we hire a consultant for the tax forms?
? _ | listening.suggestion |
* That's probably worth the cost.
- Because they're due in April.
- He sent the forms yesterday.
= "Why don't we...?" là lời đề nghị, không hỏi lý do → đáp đồng ý. "Because..." là bẫy.

@pl2_p2_07 p=2 d=5 t=office u=PLACEMENT
> W US: I can't find the contract the client signed.
? _ | listening.statement | indirect
* Mr. Ahmed was reviewing it this morning.
- They signed up for the newsletter.
- The client was very satisfied.
= Câu trần thuật (không tìm thấy hợp đồng) → gợi ý ai đang giữ nó là phản hồi hợp lý.

// Part 3 — 3 conversations
@pl2_p3_01 p=3 d=2 t=retail u=PLACEMENT
> M US: Excuse me, I bought this printer here last week, but it won't connect to my computer.
> W CA: I'm sorry to hear that. Do you have your receipt?
> M US: Yes, here it is.
> W CA: Thanks. Since it's still within thirty days, I can exchange it for a new one. Or, if you prefer, our technician can look at it this afternoon.
> M US: I'll just take a new one, please.
? What is the man's problem? | listening.problem |
* A device does not work properly.
- He lost his receipt.
- A delivery is late.
- He was charged twice.
= Máy in không kết nối được với máy tính.
? What does the woman ask for? | listening.request | d=1
* Proof of purchase
- A phone number
- A credit card
- An instruction manual
= "Do you have your receipt?" — hóa đơn là bằng chứng mua hàng.
? What will the man most likely receive? | listening.next_action | d=3
* A replacement printer
- A full refund
- A repair appointment
- A discount coupon
= Anh ấy chọn đổi máy mới ("I'll just take a new one").
~ receipt, exchange, technician

@pl2_p3_02 p=3 d=3 t=events u=PLACEMENT
> W UK: Daniel, how are the preparations for the company anniversary dinner going?
> M US: Pretty well. The hotel confirmed the ballroom, and the band is booked. But the printing shop says the invitations won't be ready until next Thursday.
> W UK: That's cutting it close. The dinner is only two weeks away.
> M US: I know. I was thinking we could send an e-mail invitation now and mail the printed cards later.
> W UK: Good idea. Let's do that.
? What event are the speakers preparing for? | listening.main_idea | d=2
* A company celebration
- A product launch
- A music concert
- A hotel opening
= Bữa tối kỷ niệm thành lập công ty.
? What does the woman mean when she says, "That's cutting it close"? | listening.implied_meaning | d=4
* There is little time left.
- The cost is too high.
- The location is too small.
- The design is not correct.
= Thiệp in xong muộn trong khi chỉ còn hai tuần → "sát giờ".
? What do the speakers agree to do? | listening.suggestion |
* Send electronic invitations first
- Find a different printing shop
- Postpone the dinner
- Hire another band
= "send an e-mail invitation now and mail the printed cards later".
~ ballroom, invitation

@pl2_p3_03 p=3 d=4 t=manufacturing u=PLACEMENT
> M CA: Hi, Olivia. I've noticed that the packaging line has been stopping several times a day this week.
> W US: Yes, the sensor on the labeling machine keeps giving false errors. The manufacturer is sending a replacement part, but it won't arrive until Monday.
> M CA: We can't afford to fall behind on the Grayson order. Can we run the line manually until then?
> W US: We could, but we'd need two extra workers on each shift. I'll check with Human Resources about bringing in temporary staff.
? What is causing the problem? | listening.reason | d=3
* A faulty sensor
- A shortage of labels
- A power outage
- A late shipment of boxes
= "the sensor on the labeling machine keeps giving false errors".
? Why is the man concerned? | listening.detail |
* An order might be delayed.
- A machine is too expensive.
- A worker was injured.
- A client canceled a contract.
= "We can't afford to fall behind on the Grayson order".
? What does the woman say she will do? | listening.next_action | d=5
* Ask about hiring short-term workers
- Call the manufacturer again
- Repair the machine herself
- Cancel the Monday shift
= "I'll check with Human Resources about bringing in temporary staff".
~ sensor, fall behind, temporary staff

// Part 4 — 2 talks
@pl2_p4_01 p=4 d=3 t=office u=PLACEMENT
> M US: Before we finish today's staff meeting, I have an update about our office kitchen. Starting next week, the old coffee machine will be replaced with a new one that also makes tea and hot chocolate. During the installation on Monday morning, the kitchen will be closed until eleven. Also, a reminder: please don't leave food in the refrigerator over the weekend. It gets cleaned out every Friday afternoon.
? Where most likely are the listeners? | listening.audience | d=2
* At a staff meeting
- At a coffee shop
- At a trade fair
- At a cooking class
= "Before we finish today's staff meeting".
? What will happen on Monday morning? | listening.detail |
* A machine will be installed.
- A meeting will be canceled.
- Free drinks will be offered.
- The refrigerator will be repaired.
= Lắp máy pha cà phê mới, bếp đóng cửa đến 11 giờ.
? What are listeners reminded to do? | listening.request | d=4
* Remove their food before the weekend
- Clean the kitchen on Friday
- Bring their own cups
- Sign up for a schedule
= Đừng để đồ ăn trong tủ lạnh qua cuối tuần.
~ installation, clean out

@pl2_p4_02 p=4 d=4 t=health u=PLACEMENT
> W UK: Thank you for calling Parkview Dental Clinic. Our office is currently closed. Our regular hours are Monday through Friday, eight A.M. to six P.M. Please note that starting in May, we will also be open on Saturday mornings. If you would like to book or change an appointment, you can now do so on our Web site at any time. If you are experiencing a dental emergency, please press one to be connected to the doctor on call.
? What kind of business recorded the message? | listening.speaker_identity | d=2
* A dental clinic
- A pharmacy
- A fitness center
- An insurance company
= "Parkview Dental Clinic".
? What change is mentioned? | listening.detail | d=4
* The business will open on additional days.
- The business will move to a new location.
- A new doctor will join the staff.
- Prices will increase in May.
= Từ tháng Năm mở thêm sáng thứ Bảy.
? Why would a listener press one? | listening.detail | d=5
* To get urgent help
- To change an appointment
- To leave a message
- To hear the hours again
= Nhấn 1 khi có cấp cứu nha khoa để gặp bác sĩ trực.
~ on call, emergency

// Part 5 — 12 incomplete sentences
@pl2_p5_01 p=5 d=1 t=office u=PLACEMENT
? The conference room ___ cleaned every evening by the night staff. | grammar.passive |
* is
- are
- has
- does
= Bị động "is cleaned"; chủ ngữ số ít "The conference room".

@pl2_p5_02 p=5 d=1 t=travel u=PLACEMENT
? Mr. Patel will arrive in Tokyo ___ Thursday morning. | grammar.preposition |
* on
- at
- in
- by
= "on + ngày (trong tuần)".

@pl2_p5_03 p=5 d=2 t=retail u=PLACEMENT
? Customers can return items ___ thirty days of purchase. | grammar.preposition |
* within
- during
- between
- along
= "within + khoảng thời gian" (trong vòng 30 ngày).

@pl2_p5_04 p=5 d=2 t=hr u=PLACEMENT
? Ms. Ford is the ___ candidate for the position because of her experience. | grammar.comparison |
* strongest
- strong
- stronger
- strongly
= "the + so sánh nhất" → "strongest".

@pl2_p5_05 p=5 d=3 t=marketing u=PLACEMENT
? The survey results were ___ than the marketing team had expected. | grammar.comparison |
* more positive
- most positive
- positively
- positive
= Có "than" → so sánh hơn "more positive".

@pl2_p5_06 p=5 d=3 t=office u=PLACEMENT
? Neither the manager ___ her assistant was available to sign the form. | grammar.correlative |
* nor
- or
- and
- but
= Cặp liên từ "neither ... nor".

@pl2_p5_07 p=5 d=3 t=facilities u=PLACEMENT
? The building manager had the broken windows ___ last week. | grammar.causative |
* replaced
- replace
- replacing
- to replace
= Thể truyền khiến "have + vật + V3".

@pl2_p5_08 p=5 d=4 t=finance u=PLACEMENT
? The company's revenue has grown ___ since it entered the Asian market. | vocab.adverb |
* steadily
- steady
- steadiness
- steadier
= Trạng từ bổ nghĩa cho động từ "has grown".

@pl2_p5_09 p=5 d=4 t=events u=PLACEMENT
? ___ the heavy rain, the outdoor concert will take place as planned. | grammar.prep_conj |
* Despite
- Although
- Even though
- However
= Phía sau là cụm danh từ ("the heavy rain") → giới từ "Despite". "Although/Even though" cần mệnh đề; "However" là trạng từ nối câu.

@pl2_p5_10 p=5 d=4 t=manufacturing u=PLACEMENT
? The inspector reported that ___ of the new equipment met the safety standards. | grammar.quantifier |
* much
- many
- several
- a few
= "equipment" là danh từ không đếm được → "much of"; "many/several/a few" chỉ đi với danh từ đếm được số nhiều.

@pl2_p5_11 p=5 d=5 t=office u=PLACEMENT
? Only after the system had been tested ___ to all departments. | grammar.inversion |
* was it released
- it was released
- it released
- was released it
= "Only after + mệnh đề" đứng đầu câu → đảo ngữ ở mệnh đề chính: "was it released".

@pl2_p5_12 p=5 d=5 t=hr u=PLACEMENT
? The training manual, ___ was revised last month, now includes a section on data security. | grammar.relative_clause |
* which
- that
- what
- where
= Mệnh đề quan hệ không xác định (có dấu phẩy) → "which"; không dùng "that" sau dấu phẩy.

// Part 6 — 1 text
@pl2_p6_01 p=6 d=3 t=retail u=PLACEMENT
# email | To: Valued Customers | From: Greenway Books | Subject: Loyalty program update
Dear Valued Customer,

We are writing to let you know about some changes to our loyalty program. Beginning on August 1, members will earn two points for every dollar they [[1]], instead of one.

In addition, points will no longer expire at the end of the year. [[2]]

To take advantage of these benefits, simply show your membership card at checkout. If you have [[3]] your card, you can request a new one at any of our stores.

We look forward to [[4]] you soon.

Greenway Books
? _ | grammar.subject_verb | d=2
* spend
- spends
- spending
- to spend
= Mệnh đề "they ___" cần động từ chia theo chủ ngữ số nhiều "they" → "spend".
? _ | reading.sentence_insertion | d=4
* You can save them for as long as you like.
- Our new store will open downtown in the fall.
- We are looking for part-time cashiers this summer.
- Please return any overdue books to the front desk.
= Câu trước nói điểm không còn hết hạn → câu chèn "giữ bao lâu tùy thích" tiếp ý trực tiếp.
? _ | vocab.verb | d=3
* misplaced
- displaced
- replaced
- placed
= "misplace a card" = để lạc mất thẻ → xin thẻ mới.
? _ | grammar.gerund_infinitive | d=4
* seeing
- see
- to see
- seen
= "look forward to + V-ing".
~ loyalty program, expire, checkout

// Part 7 — 3 single texts
@pl2_p7_01 p=7 d=2 t=transportation u=PLACEMENT
# notice | Notice
Harbor Line Ferry Service

Due to scheduled maintenance, the 7:00 A.M. ferry to Pine Island will not run on Saturday, September 6. The first ferry that day will leave at 9:00 A.M. All other departures will follow the regular schedule. Passengers holding tickets for the 7:00 A.M. trip may use them on any ferry that day.
? Why will a ferry not run? | reading.reason |
* Work will be done on it.
- The weather will be bad.
- Too few tickets were sold.
- The island is closed.
= "Due to scheduled maintenance".
? What is true about tickets for the 7:00 A.M. trip? | reading.detail | d=3
* They are valid for other trips that day.
- They will be fully refunded.
- They must be exchanged at the office.
- They can be used on Sunday.
= "may use them on any ferry that day".
~ maintenance, departure

@pl2_p7_02 p=7 d=3 t=technology u=PLACEMENT
# text_message | Text message chain
Lena Ortiz [10:12 A.M.]: Hi Marcus, the projector in Room 4 isn't working, and my training session starts at 11.
Marcus Webb [10:14 A.M.]: Did you check the cable? It sometimes comes loose.
Lena Ortiz [10:15 A.M.]: Yes, it's connected. The screen just stays blue.
Marcus Webb [10:17 A.M.]: OK. Room 6 is free all morning and has the same setup. I'll unlock it for you now.
Lena Ortiz [10:18 A.M.]: You're a lifesaver. I'll tell the participants.
? Why does Ms. Ortiz contact Mr. Webb? | reading.purpose | d=2
* To report a technical problem
- To cancel a training session
- To ask for a meeting agenda
- To borrow a laptop
= Máy chiếu ở phòng 4 không hoạt động.
? What does Mr. Webb offer to do? | reading.offer |
* Open a different room
- Buy a new projector
- Replace a cable
- Lead the training session
= "Room 6 is free ... I'll unlock it for you now".
? At 10:18 A.M., what does Ms. Ortiz most likely mean when she writes, "You're a lifesaver"? | reading.implied_meaning | d=4
* She is grateful for Mr. Webb's quick help.
- She thinks the room is unsafe.
- She wants Mr. Webb to attend the session.
- She has solved the problem herself.
= Cách nói cảm ơn vì được giúp kịp thời.
~ come loose, setup

@pl2_p7_03 p=7 d=4 t=finance u=PLACEMENT
# letter | Letter
Coastal Credit Union
48 Bay Road, Fairport

May 20

Dear Mr. Nakamura,

Thank you for your application for a home improvement loan. —[1]— We are pleased to inform you that it has been approved in the amount of $15,000.

The funds will be transferred to your checking account within five business days. —[2]— Your first monthly payment of $310 will be due on July 1.

Please note that you may pay off the loan early at any time without a penalty. —[3]— If you have any questions, contact your loan officer, Ms. Rivera, at 555-0187. —[4]—

Sincerely,
Coastal Credit Union
? Why was the letter sent? | reading.purpose | d=3
* To confirm that a loan was approved
- To request more documents
- To announce new interest rates
- To introduce a new loan officer
= "it has been approved in the amount of $15,000".
? When must the first payment be made? | reading.detail |
* On July 1
- On May 20
- Within five business days
- At the end of the year
= "Your first monthly payment ... will be due on July 1".
? What is indicated about the loan? | reading.not_true | d=4
* It can be repaid ahead of schedule.
- It has a variable interest rate.
- It must be used within a month.
- It requires a monthly visit to the branch.
= "you may pay off the loan early at any time without a penalty".
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "You will receive a text message when the transfer is complete." | reading.sentence_insertion | d=5
* [2]
- [1]
- [3]
- [4]
= Ngay sau câu nói tiền sẽ được chuyển vào tài khoản trong 5 ngày làm việc.
~ approve, penalty, pay off
