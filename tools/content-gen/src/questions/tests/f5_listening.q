// Full test 5 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f5_p1_01 p=1 d=1 t=office u=TEST img=f5_p1_01.jpg
img: A white cabinet has many wide, flat drawers. The two bottom drawers have been pulled open, and papers are inside. No one is in the picture.
? _ | listening.photo_state | person_absent
* Some drawers have been left open.
- A man is closing a drawer.
- A cabinet is being painted.
- Some papers are being thrown away.
= Không có người → loại câu hành động. Hai ngăn kéo dưới đang mở (trạng thái "have been left open").
~ drawer, cabinet

@f5_p1_02 p=1 d=1 t=transportation u=TEST img=f5_p1_02.jpg
img: Cars are parked in a row along a quiet street lined with trees and tall brick houses. A motorcycle and a bicycle are near the steps. Nobody is visible.
? _ | listening.photo_state | person_absent
* Some cars are parked along a street.
- Some cars are stopped at a traffic light.
- A man is riding a motorcycle.
- Some trees are being planted.
= Không có người. Xe hơi đậu dọc con phố (trạng thái).
~ park, line (a street)

@f5_p1_03 p=1 d=2 t=retail u=TEST img=f5_p1_03.jpg
img: Rows of sunglasses with price tags are displayed on a stand in a shop. No customers are visible.
? _ | listening.photo_state | person_absent
* Some sunglasses are on display.
- A woman is trying on some sunglasses.
- Some price tags are being removed.
- A stand is being assembled.
= Không có người → loại "trying on". Kính râm được trưng bày thành hàng.
~ on display, price tag

@f5_p1_04 p=1 d=2 t=outdoors u=TEST img=f5_p1_04.jpg
img: A person is walking along the edge of the water on a sandy beach. Several dogs are running in the shallow waves.
? _ | listening.photo_action |
* Some dogs are playing near the water.
- Some people are swimming far out at sea.
- A woman is building a sandcastle.
- Some boats are approaching the shore.
= Mấy chú chó đang chạy nhảy ở mép nước. Không có ai bơi xa, xây lâu đài cát hay thuyền nào.
~ shore, wave

@f5_p1_05 p=1 d=3 t=office u=TEST img=f5_p1_05.jpg
img: A conference room with a long table and gray chairs on both sides. A glass board hangs on the wall at the far end. The room is empty.
? _ | listening.photo_state | person_absent
* Chairs have been placed along both sides of a table.
- A meeting is taking place.
- Some chairs are being stacked.
- Someone is writing on a board.
= Phòng trống → loại câu có người. Ghế đã được xếp hai bên bàn dài.
~ conference room, along both sides

@f5_p1_06 p=1 d=3 t=construction u=TEST img=f5_p1_06.jpg
img: Stacks of wooden flooring boards are strapped together on a sidewalk. A red safety helmet and a water bottle have been left on top.
? _ | listening.photo_state | related_object
* Some building materials have been stacked up.
- A worker is putting on a helmet.
- Some boards are being cut.
- A sidewalk is being swept.
= Không có người. Vật liệu (ván sàn) đã được chồng lên nhau; mũ bảo hộ chỉ được để trên đó, không ai đang đội.
~ building materials, stack up

// Part 2 — 25 question-response items
@f5_p2_01 p=2 d=1 t=office u=TEST
> W CA: Where did the caterers leave the extra folding chairs?
? _ | listening.wh_question | wrong_wh
* In the storage room downstairs.
- About forty people.
- It starts at one.
= Hỏi Where → nơi chốn.

@f5_p2_02 p=2 d=1 t=dining u=TEST
> M UK: Who recommended this Thai restaurant?
? _ | listening.wh_question | wrong_wh
* My colleague Sophie did.
- Around seven tonight.
- Yes, it's very spicy.
= Hỏi Who → người.

@f5_p2_03 p=2 d=1 t=hr u=TEST
> W AU: When does the new receptionist start?
? _ | listening.wh_question | wrong_wh
* Next Monday morning.
- At the front desk.
- She's very friendly.
= Hỏi When → thời gian.

@f5_p2_04 p=2 d=1 t=technology u=TEST
> M CA: How do visitors log on to the lobby Wi-Fi network?
? _ | listening.wh_question | wrong_wh
* The password is on the wall.
- It's very fast.
- In the lobby.
= Hỏi How → cách làm.

@f5_p2_05 p=2 d=2 t=travel u=TEST
> W US: Why was the ferry to the island canceled?
? _ | listening.wh_question | wrong_wh
* The sea is too rough today.
- It takes forty minutes.
- At the harbor office.
= Hỏi Why → lý do.

@f5_p2_06 p=2 d=2 t=office u=TEST
> M AU: Did you finish proofreading the annual report?
? _ | listening.yes_no |
* I'm on the last page now.
- It was a good year.
- Yes, I read the news.
= Trả lời gián tiếp: sắp xong.

@f5_p2_07 p=2 d=2 t=retail u=TEST
> W UK: Would you like to pay with cash or by card?
? _ | listening.choice |
* By card, please.
- Yes, I'd like to.
- At the register.
= Chọn một phương án.

@f5_p2_08 p=2 d=2 t=events u=TEST
> M UK: The banquet hall needs more decorations.
? _ | listening.statement |
* I'll get some flowers from the shop.
- About two hundred guests.
- The decorators were here.
= Phản hồi bằng giải pháp.

@f5_p2_09 p=2 d=2 t=finance u=TEST
> W CA: How much did the new photocopier cost?
? _ | listening.wh_question | wrong_wh
* Just under two thousand dollars.
- About fifty pages a minute.
- From an office supplier.
= Hỏi How much → giá.

@f5_p2_10 p=2 d=2 t=transportation u=TEST
> M CA: Is the subway running on schedule this morning?
? _ | listening.yes_no |
* There's a short delay on the green line.
- I'll take a taxi tomorrow.
- Yes, it's on the schedule.
= Trả lời gián tiếp: có chậm trễ.

@f5_p2_11 p=2 d=2 t=office u=TEST
> W AU: Could you sign this delivery form for me?
? _ | listening.request |
* Of course, where should I sign?
- The delivery was late.
- It's a nice design.
= Đồng ý ký.

@f5_p2_12 p=2 d=3 t=marketing u=TEST
> M UK: What did the focus group think of the new logo?
? _ | listening.wh_question | wrong_wh
* Most of them liked it.
- Twelve participants.
- It's on the packaging.
= Hỏi ý kiến → phản hồi.

@f5_p2_13 p=2 d=3 t=hr u=TEST
> W US: Aren't you going to the farewell party for Mr. Ito?
? _ | listening.negative_question |
* I'll stop by after work.
- He's moving to Osaka.
- It was a great party.
= Trả lời: sẽ ghé sau giờ làm.

@f5_p2_14 p=2 d=3 t=office u=TEST
> M AU: Why don't you take a break before the next meeting?
? _ | listening.suggestion |
* Thanks, I could use some coffee.
- Because it's broken.
- The next one is at three.
= Đồng ý với lời đề nghị.

@f5_p2_15 p=2 d=3 t=manufacturing u=TEST
> W CA: Which supplier provides our packaging materials?
? _ | listening.wh_question | wrong_wh
* Delta Packaging in Ohio.
- In large cardboard boxes.
- They arrived on Monday.
= Hỏi Which → nhà cung cấp cụ thể.

@f5_p2_16 p=2 d=3 t=travel u=TEST
> M CA: You booked the hotel near the convention center, didn't you?
? _ | listening.tag_question |
* Yes, it's just a five-minute walk.
- The convention starts Monday.
- I prefer a booking online.
= Xác nhận + chi tiết.

@f5_p2_17 p=2 d=3 t=retail u=TEST
> W UK: Should we put the winter coats on sale now or next month?
? _ | listening.choice |
* Let's wait until December.
- They're very warm.
- Yes, they're on the rack.
= Chọn thời điểm.

@f5_p2_18 p=2 d=3 t=office u=TEST
> M UK: Whose laptop is this on the conference table?
? _ | listening.wh_question | wrong_wh
* I think it's Laura's.
- It has a large screen.
- The conference was useful.
= Hỏi Whose → của ai.

@f5_p2_19 p=2 d=3 t=dining u=TEST
> W AU: Would you mind if I opened the window in here?
? _ | listening.request |
* Go ahead, it's a little warm.
- I'll have the soup.
- It's open until nine.
= Cho phép mở cửa sổ.

@f5_p2_20 p=2 d=4 t=office u=TEST
> M CA: When will the quarterly figures be ready?
? _ | listening.wh_question | indirect
* Accounting is still checking them.
- Four times a year.
- They're higher than last year.
= Trả lời gián tiếp: còn đang kiểm tra.

@f5_p2_21 p=2 d=4 t=hr u=TEST
> W US: I heard the company is opening a branch in Seoul.
? _ | listening.statement |
* Yes, it was announced yesterday.
- A branch of the tree.
- I've never been to Seoul's airport.
= Xác nhận thông tin.

@f5_p2_22 p=2 d=4 t=finance u=TEST
> M AU: Didn't the client pay the invoice last week?
? _ | listening.negative_question | indirect
* Let me check our bank statement.
- It was a large invoice.
- Last week was busy.
= Đề nghị kiểm tra.

@f5_p2_23 p=2 d=4 t=events u=TEST
> W CA: How many people have confirmed for the dinner?
? _ | listening.wh_question | indirect
* I haven't counted the replies yet.
- At the Italian place.
- It was delicious.
= Trả lời gián tiếp: chưa đếm.

@f5_p2_24 p=2 d=4 t=office u=TEST
> M UK: Is the projector in Room B working again?
? _ | listening.yes_no | indirect
* The technician is coming this afternoon.
- I'll project the sales.
- It's in Room A.
= Gián tiếp: chưa sửa, thợ chiều nay đến.

@f5_p2_25 p=2 d=4 t=marketing u=TEST
> W UK: Let's run the radio ad again in March.
? _ | listening.suggestion |
* Do we still have money in the budget?
- I ran five kilometers.
- The radio is on the shelf.
= Hỏi lại về ngân sách.

// Part 3 — 13 conversations
@f5_p3_01 p=3 d=3 t=office u=TEST
> M CA: Hi, Olivia. Do you know if the supply order came in? I need more toner for the printer.
> W UK: It came this morning, but the toner wasn't included. The supplier said it's out of stock.
> M CA: That's a problem. I have to print the training manuals today.
> W UK: The marketing department might have an extra cartridge. Why don't you ask them?
? What does the man need? | listening.detail | word_repeat
* Ink for a printing device
- Copies of some training manuals
- A list of office suppliers
- Help from the marketing department
= Cần mực in (toner). B lặp "training manuals" — thứ anh cần in, không phải thứ anh cần có.
? What problem does the woman mention? | listening.problem | word_repeat
* A product is currently unavailable.
- A supply order did not arrive.
- The printer stopped working this morning.
- The training was postponed.
= Toner "out of stock". B sai: đơn hàng đã tới sáng nay.
? What does the woman suggest the man do? | listening.suggestion |
* Check with colleagues in another team
- Contact a different supplier
- Print the manuals another day
- Send the manuals by e-mail
= "The marketing department might have an extra cartridge."

@f5_p3_02 p=3 d=2 t=travel u=TEST
> W AU: Good afternoon, Skyway Airlines. How can I help you?
> M US: Hi, I'm booked on a flight to Chicago tomorrow, but my meeting was moved to Thursday. Can I change my flight?
> W AU: Yes, there's a flight on Wednesday evening with seats available. There's a fifty-dollar change fee.
> M US: That's fine. Please go ahead.
? Why is the man calling? | listening.purpose |
* To change a flight
- To cancel a meeting
- To book a hotel
- To ask about baggage
= Đổi chuyến bay.
? Why does the man need to change his plans? | listening.reason |
* A meeting was rescheduled.
- He is feeling sick.
- His flight was canceled.
- He missed his flight.
= Cuộc họp dời sang thứ Năm.
? What does the woman mention? | listening.detail |
* A fee
- A discount
- A seat upgrade
- A meal option
= Phí đổi 50 đô.

@f5_p3_03r p=3 d=2 t=dining u=TEST
> M1 US: Hi, we have a reservation for four at seven o'clock under Bennett. Two more people are on their way.
> W UK: Welcome, Mr. Bennett. Your table is ready by the window. Would you like to see the drinks menu while you wait?
> M2 CA: Yes, please. Also, is the kitchen still serving the seafood special that was in the newspaper?
> W UK: It is, but only until eight thirty, so you might want to order it early.
> M1 US: Thanks. We'll order as soon as the others arrive.
? Where is the conversation taking place? | listening.location |
* At a restaurant
- At a newspaper office
- At a fish market
- At a hotel front desk
= Đặt bàn, bàn cạnh cửa sổ, thực đơn đồ uống → nhà hàng.
? What does one of the men ask about? | listening.detail |
* A special dish
- A table by the window
- The price of drinks
- A parking area
= "is the kitchen still serving the seafood special".
? What does the woman suggest? | listening.suggestion |
* Ordering a dish soon
- Changing a reservation
- Reading a newspaper article
- Sitting at a different table
= "only until eight thirty, so you might want to order it early".
~ reservation, special, serve

@f5_p3_04 p=3 d=4 t=hr u=TEST
> W US: Steve, the new hires are starting on Monday. Is their equipment ready?
> M AU: The laptops are set up, but their ID badges haven't been printed yet.
> W US: They'll need badges to enter the building. Can you take care of it?
> M AU: Sure. The security office needs photos first. I'll ask the new employees to e-mail them today.
? What are the speakers preparing for? | listening.main_idea | word_repeat
* Staff who will soon join the company
- A visit from the security office
- A photo session for the company Web site
- The delivery of new laptops
= Nhân viên mới bắt đầu thứ Hai. B, C, D lặp "security office", "photos", "laptops".
? What does the woman say the new employees need? | listening.detail |
* Identification to access the building
- Training on their laptops
- Contracts signed by a manager
- Passwords for the computer system
= "They'll need badges to enter the building."
? What will the man do today? | listening.next_action | wrong_speaker
* Ask the new staff to send pictures
- Print the ID badges
- Take photos of the new employees
- Visit the security office
= "I'll ask the new employees to e-mail them (photos) today." B chưa làm được vì cần ảnh trước.

@f5_p3_05 p=3 d=3 t=retail u=TEST
> M CA: Hi, I bought a printer here last week, and it keeps saying the paper is jammed, even when it isn't.
> W UK: I'm sorry to hear that. Is it still under warranty?
> M CA: Yes, it comes with a one-year warranty.
> W UK: Then we can send it to the manufacturer for repair, which takes about ten days, or exchange it for a new one today.
> M CA: I'll take the exchange. I need it for work.
? What problem does the man report? | listening.problem |
* A device shows an error.
- A device was not delivered.
- He was overcharged.
- A part is missing.
= Báo kẹt giấy dù không kẹt.
? What does the woman ask about? | listening.detail |
* A warranty
- A receipt
- A delivery date
- A model number
= Hỏi về bảo hành.
? What will the man most likely do? | listening.next_action |
* Get a replacement
- Send the printer for repair
- Ask for a refund
- Buy a different brand
= Chọn đổi máy mới.

@f5_p3_06 p=3 d=3 t=media u=TEST
> W AU: Thanks for coming in, Mr. Barnes. We're excited to have you on our radio show tomorrow.
> M UK: Thank you. Should I prepare anything special?
> W AU: Just be ready to talk about your new cookbook. Listeners may also call in with questions.
> M UK: Great. Would it be all right if I brought a few copies to give away?
> W AU: That would be wonderful. Our listeners will love it.
? Who most likely is the man? | listening.speaker |
* An author
- A radio host
- A chef at the station
- A sound engineer
= Có sách nấu ăn mới.
? According to the woman, what may happen during the show? | listening.detail |
* Listeners will ask questions.
- A recipe will be cooked.
- A prize will be announced.
- A guest will perform.
= Thính giả gọi điện đặt câu hỏi.
? What does the man offer to do? | listening.offer |
* Bring some free books
- Cook a meal
- Arrive early
- Record an advertisement
= Mang sách để tặng.

@f5_p3_07 p=3 d=4 t=construction u=TEST
> M US: Linda, the city inspector visited the building site this morning.
> W CA: How did it go?
> M US: Mostly fine, but he said the safety fence along the street isn't high enough. We have to fix it before work continues.
> W CA: Okay. I'll order taller fence panels today. Hopefully we only lose one day.
? What happened this morning? | listening.detail |
* A site was checked by a city official.
- Some fence panels were delivered.
- Construction work was completed.
- A street was closed to traffic.
= "the city inspector visited the building site this morning".
? What must be done before work can continue? | listening.problem | word_repeat
* A barrier must be raised.
- A new permit must be obtained.
- The street must be cleaned.
- The inspector must return.
= Hàng rào chưa đủ cao → phải sửa. D lặp "inspector".
? What does the woman mean when she says, "Hopefully we only lose one day"? | listening.implied_meaning | implied_meaning
* She expects a short delay.
- She is worried about a lost delivery.
- She wants to take a day off.
- She thinks the inspector made a mistake.
= Hy vọng chỉ chậm một ngày.

@f5_p3_08r p=3 d=4 t=office u=TEST
> W1 US: Daniel, Priya and I are putting together the agenda for Monday's department meeting. Is there anything you'd like to add?
> M AU: Yes, I'd like ten minutes to talk about the new expense reporting software.
> W2 UK: The agenda's already pretty full. Could you send everyone an e-mail about it instead?
> M AU: I could, but most people never open those attachments.
> W1 US: Fair enough. We'll give you ten minutes at the end, then.
> W2 UK: In that case, please keep it short. Several people have to leave at eleven for a client call.
? What are the women preparing? | listening.main_idea |
* A meeting agenda
- A training manual
- An expense report
- A client presentation
= "putting together the agenda for Monday's department meeting".
? What does the man imply when he says, "most people never open those attachments"? | listening.implied_meaning | d=5
* An e-mail would not be effective.
- The software is difficult to use.
- He did not receive a file.
- His e-mail account is full.
= Phản hồi đề nghị gửi e-mail → anh cho rằng gửi e-mail sẽ không ai đọc, nên cần trình bày trực tiếp.
? Why should the man keep his talk short? | listening.reason |
* Some people must leave early.
- The room is booked for another meeting.
- The software is still being tested.
- The manager will be absent.
= "Several people have to leave at eleven for a client call".
~ agenda, expense report, attachment

@f5_p3_09 p=3 d=4 t=finance u=TEST
> M AU: Michelle, I've been looking at our office expenses. Our electricity bill went up thirty percent this quarter.
> W US: That's a lot. I think the old air conditioners are the problem. They use too much power.
> M AU: Replacing them would be expensive, though.
> W US: True, but the city offers rebates for energy-efficient equipment. I'll find out how much we could get back.
? What are the speakers mainly discussing? | listening.main_idea |
* Rising energy costs
- A new office location
- Employee salaries
- A broken computer
= Hóa đơn điện tăng.
? What does the woman think is causing the problem? | listening.reason |
* Old equipment
- Longer working hours
- Higher rates
- More employees
= Máy lạnh cũ tốn điện.
? What will the woman do? | listening.next_action |
* Research a rebate program
- Call the electric company
- Buy new air conditioners
- Reduce working hours
= Tìm hiểu khoản hoàn tiền.

@f5_p3_10 p=3 d=4 t=events u=TEST
> W CA: Hi, Derek. Hi, Monica. Let's finalize plans for the company picnic. The park we wanted is booked that weekend.
> M UK: What about Riverside Gardens? It has a big covered area in case it rains.
> W AU: I like that idea. But it's farther from the office. Some people don't have cars.
> W CA: We could rent a bus. Monica, can you get a price quote?
> W AU: Sure, I'll call a bus company this afternoon.
? What problem does the first woman mention? | listening.problem | word_repeat
* A preferred venue is not available.
- The bus company is too expensive.
- Riverside Gardens has no covered area.
- The picnic date has to be changed.
= "The park we wanted is booked that weekend." C ngược: Riverside có khu có mái.
? Why does the man recommend Riverside Gardens? | listening.reason | wrong_speaker
* It offers shelter from bad weather.
- It is close to the office.
- It has a large parking area.
- It is less expensive.
= "a big covered area in case it rains". B là điều Monica lo (xa văn phòng).
? What will Monica do this afternoon? | listening.next_action | word_repeat
* Find out the cost of a vehicle rental
- Book Riverside Gardens
- Drive some coworkers to the park
- Send a price list to Derek
= Gọi công ty xe buýt để hỏi giá.

@f5_p3_11 p=3 d=4 t=transportation u=TEST
g: Parking Rates — City Garage
g| Duration | Rate
g| Up to 1 hour | $4
g| Up to 3 hours | $9
g| Up to 6 hours | $15
g| All day | $22
> M CA: Hi, I'm meeting a client nearby. How much is it to park here?
> W AU: It depends on how long you stay. How long is your meeting?
> M CA: About two hours, but I might have lunch afterward, so maybe four hours in total.
> W AU: Okay. You pay when you leave. Just keep your ticket with you, and you can pay at the machine by the exit.
? Why is the man in the area? | listening.purpose |
* To meet a client
- To go shopping
- To see a doctor
- To attend a class
= Gặp khách hàng.
? Look at the graphic. How much will the man most likely pay? | listening.graphic | d=4
* $15
- $4
- $9
- $22
= Khoảng 4 tiếng → mức tới 6 giờ $15.
? What does the woman tell the man to do? | listening.request |
* Keep his ticket
- Pay in advance
- Park on the top floor
- Show his ID
= Giữ vé.

@f5_p3_12r p=3 d=4 t=technology u=TEST
g: Phone Plans
g| Plan | Data | Calls | Price per month
g| Lite | 5 GB | 300 minutes | $20
g| Smart | 15 GB | Unlimited | $35
g| Pro | 40 GB | Unlimited | $50
g| Max | Unlimited | Unlimited | $70
> W CA: Hi, I'd like to change my phone plan. I'm on the cheapest one now, but I keep going over my data limit.
> M US: How much data do you think you need?
> W CA: I started a new job, and I watch training videos on the train every day. Probably around thirty gigabytes a month. I don't want to pay for unlimited, though.
> M US: Then this plan should be enough. The change will start on your next billing date.
? Why does the woman want to change her plan? | listening.reason |
* She uses more data than her plan allows.
- She is moving to a new country.
- Her phone was damaged.
- Her bill was incorrect.
= "I keep going over my data limit".
? Look at the graphic. How much will the woman pay each month? | listening.graphic | d=4
* $50
- $20
- $35
- $70
= Cần khoảng 30 GB, không muốn gói không giới hạn → gói Pro (40 GB) = $50.
? When will the change take effect? | listening.detail |
* On the next billing date
- Immediately
- At the end of the year
- After a new contract is signed
= "The change will start on your next billing date".
~ data limit, billing date, unlimited

@f5_p3_13r p=3 d=5 t=marketing u=TEST
g: Customer Survey — Reasons for Choosing Us
g| Reason | Percentage
g| Low prices | 41%
g| Fast delivery | 27%
g| Product quality | 20%
g| Customer service | 12%
> M UK: Here are the survey results. I was surprised that our customer service came last.
> W AU: Me too, but the second most common reason is the one I want to focus on. Our competitors are getting faster.
> M UK: Right. If they start delivering in one day, we could lose a lot of customers.
> W AU: Let's look at opening a second warehouse in the north. I'll ask the logistics team for a cost estimate.
? What are the speakers discussing? | listening.main_idea |
* The results of a survey
- A new advertising campaign
- A customer complaint
- A competitor's prices
= "Here are the survey results".
? Look at the graphic. What percentage of customers does the woman want to focus on? | listening.graphic | d=5
* 27%
- 41%
- 20%
- 12%
= Lý do phổ biến thứ hai là "Fast delivery" = 27%.
? What will the woman ask the logistics team for? | listening.request |
* A cost estimate
- A delivery schedule
- A list of competitors
- A warehouse tour
= "I'll ask the logistics team for a cost estimate".
~ survey, competitor, warehouse

// Part 4 — 10 talks
@f5_p4_01 p=4 d=2 t=retail u=TEST
> M AU: Good evening, shoppers. Westfield Mall will be closing in fifteen minutes. Please bring your final purchases to the registers. We'd also like to remind you that this weekend is our annual summer sale, with discounts of up to fifty percent in more than eighty stores. Doors will open one hour early, at nine A.M., on Saturday and Sunday.
? Where is the announcement being made? | listening.location |
* At a shopping mall
- At a supermarket
- At an airport
- At a movie theater
= "Westfield Mall".
? What will take place this weekend? | listening.detail |
* A sale
- A concert
- A grand opening
- A fashion show
= Đợt giảm giá mùa hè.
? What will be different on Saturday and Sunday? | listening.detail |
* The mall will open earlier.
- Parking will be free.
- Some stores will be closed.
- The mall will stay open late.
= Mở sớm một giờ.

@f5_p4_02 p=4 d=3 t=office u=TEST
> W CA: Hi, Anthony, this is Grace from the front desk. A package arrived for you about an hour ago. It's quite large, so I've left it in the mail room rather than bringing it up to your office. The mail room closes at five today, so please pick it up before then. If you need help carrying it, the maintenance staff can bring a cart.
? Why is the speaker calling? | listening.purpose | word_repeat
* To say that a shipment has arrived for the listener
- To ask the listener to work at the front desk
- To report that the mail room is closed
- To request help from maintenance staff
= Báo có bưu kiện. C, D lặp "mail room", "maintenance staff".
? Why did the speaker leave the package in the mail room? | listening.reason |
* Because of its size
- Because the listener was out
- Because it needs a signature
- Because it arrived late
= "It's quite large".
? What does the speaker say the maintenance staff can do? | listening.offer |
* Supply a cart for moving the item
- Keep the mail room open late
- Deliver the package tomorrow
- Take the package to Anthony's office
= "the maintenance staff can bring a cart".

@f5_p4_03r p=4 d=3 t=travel u=TEST
> W UK: Welcome aboard the Harbor Lights evening cruise. Over the next ninety minutes, we'll sail past the city's most famous landmarks, including the old lighthouse and the new concert hall. Drinks and light snacks are available at the bar on the lower deck. If you'd like to take photos, the best spot is the upper deck. Just be careful, the wind can be strong up there. And keep an eye out for dolphins. Last night, we saw six of them.
? Where is the talk taking place? | listening.location |
* On a boat
- In a concert hall
- At a lighthouse
- At a restaurant
= "Welcome aboard the Harbor Lights evening cruise".
? Where can listeners buy food? | listening.location |
* On the lower deck
- On the upper deck
- At the lighthouse
- At the harbor
= "at the bar on the lower deck".
? Why does the speaker say, "Last night, we saw six of them"? | listening.implied_meaning | d=4
* To encourage listeners to watch for animals
- To explain why the trip was delayed
- To warn listeners about the weather
- To advertise another tour
= "để ý cá heo... tối qua thấy sáu con" → khuyến khích khách quan sát vì có khả năng thấy.
~ cruise, landmark, deck

@f5_p4_04 p=4 d=3 t=hr u=TEST
> W US: Good morning, everyone. Before we start, I want to introduce Tyler Grant, who joins us today as our new customer service manager. Tyler has over ten years of experience in the hospitality industry, most recently at the Royal Bay Hotel. He'll be leading our team of fifteen customer service agents. Tyler, would you like to say a few words?
? What is the purpose of the talk? | listening.purpose |
* To introduce a new manager
- To announce a retirement
- To explain a policy
- To present an award
= Giới thiệu quản lý mới.
? Where did Tyler Grant work before? | listening.detail |
* At a hotel
- At a bank
- At a hospital
- At an airline
= Royal Bay Hotel.
? What will happen next? | listening.next_action |
* Tyler Grant will speak.
- A video will be shown.
- The team will take a break.
- Agents will introduce themselves.
= Mời Tyler phát biểu.

@f5_p4_05 p=4 d=4 t=media u=TEST
> M CA: And now for local news. The Pinewood Public Library will reopen next Monday after a six-month renovation. The building now includes a larger children's section, a computer lab, and a rooftop reading garden. To celebrate, the library will host free events all week, including author talks and craft workshops. A full schedule is available on the library's website.
? What is the news report mainly about? | listening.main_idea | word_repeat
* A public facility that has been updated
- A new bookstore for children
- A workshop for local authors
- A city plan to build a garden
= Thư viện mở lại sau cải tạo. B, C, D lặp "children's", "author", "garden".
? What is NOT mentioned as a new feature? | listening.detail | not_mentioned
* A café
- A computer room
- An expanded area for children
- An outdoor space on the roof
= Có: khu trẻ em lớn hơn, phòng máy tính, vườn đọc sách trên mái. Không nói quán cà phê.
? What will the library do to celebrate? | listening.detail |
* Offer free activities for a week
- Give away books to visitors
- Extend its opening hours
- Hold a single event on Monday
= "host free events all week".

@f5_p4_06 p=4 d=3 t=finance u=TEST
> W UK: Hello, Mr. Ward, this is Kate from Maple Accounting. I'm preparing your tax return, and I noticed that I don't have the statement from your second bank account. Without it, I can't complete the return. The deadline is April fifteenth, so could you please send it to me by the end of this week? You can upload it securely through our client portal.
? What is the speaker working on? | listening.main_idea |
* A tax return
- A loan application
- A bank account
- A business plan
= Hồ sơ khai thuế.
? What does the speaker need? | listening.request |
* A bank statement
- A signature
- A payment
- A receipt
= Sao kê tài khoản thứ hai.
? How should Mr. Ward send the document? | listening.detail |
* Through an online portal
- By fax
- By regular mail
- In person
= Tải lên cổng khách hàng.

@f5_p4_07r p=4 d=4 t=events u=TEST
> M US: Thanks for calling, Ms. Park. This is Henry from Grandview Gardens, returning your call about the wedding reception in September. I checked the calendar, and the twentieth is available. You asked whether we could hold the ceremony outdoors. September is usually dry. But we also have a covered terrace that seats one hundred and fifty, just in case. I'd suggest coming by to see the grounds this week. I'm here every day except Monday.
? Why is the speaker calling? | listening.purpose |
* To reply to an inquiry about an event
- To confirm a payment
- To cancel a booking
- To recommend a caterer
= "returning your call about the wedding reception in September".
? What does the speaker imply when he says, "September is usually dry"? | listening.implied_meaning | d=5
* An outdoor ceremony should be possible.
- The garden needs more water.
- The price is lower in September.
- He prefers a different month.
= Trả lời câu hỏi có làm lễ ngoài trời được không → tháng 9 thường khô ráo nên được.
? What does the speaker suggest? | listening.suggestion |
* Visiting the location
- Changing the date
- Inviting fewer guests
- Booking the terrace now
= "I'd suggest coming by to see the grounds this week".
~ reception, ceremony, terrace

@f5_p4_08 p=4 d=4 t=manufacturing u=TEST
> W AU: Attention, all warehouse staff. The forklift in loading area B is out of service until further notice. A technician has been called and will arrive this afternoon. In the meantime, please use the forklift in area C for all heavy loads. Do not attempt to move large pallets by hand. Your safety is our top priority.
? What is the announcement mainly about? | listening.main_idea | word_repeat
* A machine that cannot currently be used
- The arrival of a new technician
- A change of loading areas for deliveries
- An award for workplace safety
= Xe nâng ở khu B ngừng hoạt động.
? What are the listeners asked to do in the meantime? | listening.request | word_repeat
* Use equipment in a different area
- Wait for the technician in area B
- Move pallets by hand
- Leave heavy loads until tomorrow
= Dùng xe nâng ở khu C. C ngược hẳn lời dặn.
? Why does the speaker say, "Your safety is our top priority"? | listening.implied_meaning | implied_meaning
* To stress the reason for an instruction
- To announce a new safety program
- To thank staff for their hard work
- To introduce the technician
= Nhấn mạnh lý do không được bê pallet bằng tay.

@f5_p4_09r p=4 d=4 t=marketing u=TEST
g: Social Media Followers
g| Platform | Followers
g| PhotoShare | 18,000
g| ChatLine | 9,500
g| VideoNow | 25,000
g| Linkly | 4,200
> W US: Let's look at our social media numbers. Our cooking videos have made one platform our biggest by far. But I'd like to talk about the second-largest. Its audience is mostly young professionals, exactly the customers we want for our new meal kits. Starting next month, we'll post a recipe there every day. Also, I'm happy to announce that we've hired a full-time photographer, who will join us on Monday.
? What does the speaker's company sell? | listening.detail |
* Meal kits
- Cameras
- Kitchen equipment
- Cooking classes
= "the customers we want for our new meal kits".
? Look at the graphic. Which platform will the company post recipes on? | listening.graphic | d=4
* PhotoShare
- ChatLine
- VideoNow
- Linkly
= Nền tảng lớn thứ hai → PhotoShare (18,000).
? What does the speaker announce? | listening.detail |
* A new employee will start soon.
- A product launch was delayed.
- A video won an award.
- The company is moving.
= "we've hired a full-time photographer, who will join us on Monday".
~ platform, meal kit, recipe

@f5_p4_10 p=4 d=4 t=travel u=TEST
g: Museum Floor Guide
g| Floor | Exhibit
g| 1 | Ancient Egypt
g| 2 | Dinosaurs
g| 3 | Space Exploration
g| 4 | Ocean Life
> W CA: Welcome to the National Science Museum. I'm Rosa, and I'll be your guide this morning. Unfortunately, the dinosaur exhibit is closed today while a new skeleton is being installed. So we'll start on the floor above it and then work our way up to the top. We'll end the tour with a short film in the theater on the first floor.
? Why is an exhibit closed? | listening.reason |
* A new item is being installed.
- It is being cleaned.
- It is too crowded.
- It has moved to another museum.
= Đang lắp bộ xương mới.
? Look at the graphic. Which exhibit will the tour start with? | listening.graphic | d=4
* Space Exploration
- Ancient Egypt
- Dinosaurs
- Ocean Life
= Tầng trên tầng khủng long (2) → tầng 3.
? How will the tour end? | listening.detail |
* With a film
- With a lunch
- With a gift shop visit
- With a quiz
= Xem phim ngắn.
