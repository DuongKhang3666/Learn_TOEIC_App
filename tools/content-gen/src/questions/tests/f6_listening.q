// Full test 6 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f6_p1_01 p=1 d=1 t=office u=TEST img=f6_p1_01.jpg
img: Four notice boards stand in a row beside a paved path. Papers and posters are posted on them. No one is nearby.
? _ | listening.photo_state | person_absent
* Some notices have been posted on boards.
- A woman is pinning a notice to a board.
- Some boards are being carried away.
- People are reading some posters.
= Không có người → loại các câu hành động. Thông báo đã được dán lên bảng (trạng thái).
~ notice board, post

@f6_p1_02 p=1 d=1 t=dining u=TEST img=f6_p1_02.jpg
img: A large round table in a banquet room has been set with plates, glasses, and folded pink napkins. Chairs surround the table. No guests have arrived yet.
? _ | listening.photo_state | person_absent
* A table has been set for a meal.
- Guests are eating dinner.
- A waiter is folding some napkins.
- Chairs are being moved into a room.
= Chưa có khách → không có hành động. Bàn đã được bày sẵn cho bữa ăn.
~ banquet, napkin

@f6_p1_03 p=1 d=2 t=outdoors u=TEST img=f6_p1_03.jpg
img: A sandy path leads through a formal garden. Clay flowerpots are lined up in front of tall hedges, and stone pillars stand on each side.
? _ | listening.photo_state | person_absent
* Some flowerpots have been lined up in a garden.
- A gardener is watering some plants.
- Some hedges are being trimmed.
- A path is being dug up.
= Không có người. Chậu hoa đã được xếp thành hàng (trạng thái).
~ flowerpot, hedge

@f6_p1_04 p=1 d=2 t=transportation u=TEST img=f6_p1_04.jpg
img: Many passengers with backpacks are standing on a subway platform next to a train with its doors open.
? _ | listening.photo_action |
* Some passengers are gathered on a platform.
- A train is crossing a bridge.
- Some passengers are buying tickets.
- A platform is being cleaned.
= Hành khách đang tập trung trên sân ga cạnh tàu. Không có cầu, quầy vé hay người lau dọn.
~ platform, passenger

@f6_p1_05 p=1 d=3 t=retail u=TEST img=f6_p1_05.jpg
img: T-shirts of different colors are hanging on racks along a store wall. Folded shirts are stacked on shelves below. No customers are present.
? _ | listening.photo_state | person_absent
* Some clothing is hanging on display.
- A customer is trying on a shirt.
- Some shirts are being folded.
- A clerk is unpacking some boxes.
= Không có khách → loại câu hành động. Áo được treo trưng bày; áo gấp đã nằm sẵn trên kệ, không ai đang gấp.
~ rack, fold

@f6_p1_06 p=1 d=3 t=office u=TEST img=f6_p1_06.jpg
img: Several people are standing in a room. A man is holding some papers, and a woman is holding a folder. Chairs are lined up against the wall.
? _ | listening.photo_action | related_object
* Some people are holding documents.
- Some people are sitting in a row of chairs.
- A man is hanging up a picture.
- A woman is typing on a computer.
= Mọi người đang đứng cầm giấy tờ. Hàng ghế có trong ảnh nhưng không ai ngồi.
~ document, folder

// Part 2 — 25 question-response items
@f6_p2_01 p=2 d=1 t=office u=TEST
> M AU: Where should I leave these signed contracts?
? _ | listening.wh_question | wrong_wh
* In the tray on my desk.
- By the end of the day.
- Mr. Burke signed them.
= Hỏi Where → nơi để.

@f6_p2_02 p=2 d=1 t=events u=TEST
> W UK: Who's organizing the holiday party this year?
? _ | listening.wh_question | wrong_wh
* Someone from the sales team.
- On December twentieth.
- It was a lot of fun.
= Hỏi Who → người.

@f6_p2_03 p=2 d=1 t=travel u=TEST
> M CA: What time is checkout at this hotel?
? _ | listening.wh_question | wrong_wh
* Noon, I believe.
- On the second floor.
- Two nights.
= Hỏi What time → giờ.

@f6_p2_04 p=2 d=1 t=retail u=TEST
> W US: Does your bakery deliver to offices in the suburbs?
? _ | listening.yes_no |
* Yes, for a small fee.
- It's a big suburb.
- I delivered it yesterday.
= Trả lời Yes + chi tiết.

@f6_p2_05 p=2 d=2 t=hr u=TEST
> M UK: Why did Kevin leave the company?
? _ | listening.wh_question | wrong_wh
* He got an offer from a competitor.
- Last Friday afternoon.
- He's in the lobby.
= Hỏi Why → lý do.

@f6_p2_06 p=2 d=2 t=office u=TEST
> W AU: How many copies of the agenda do you need?
? _ | listening.wh_question | wrong_wh
* Twelve should be enough.
- On colored paper.
- It's a long agenda.
= Hỏi How many → số lượng.

@f6_p2_07 p=2 d=2 t=dining u=TEST
> M AU: Should we eat inside or on the terrace?
? _ | listening.choice |
* The terrace, since it's sunny.
- Yes, let's eat.
- I've had enough, thanks.
= Chọn một phương án.

@f6_p2_08 p=2 d=2 t=technology u=TEST
> W CA: The video conference software keeps crashing.
? _ | listening.statement |
* Have you tried reinstalling it?
- The conference was in Berlin.
- A soft cushion.
= Phản hồi bằng gợi ý giải pháp.

@f6_p2_09 p=2 d=2 t=finance u=TEST
> M CA: When is the deadline for the expense reports?
? _ | listening.wh_question | wrong_wh
* The fifth of every month.
- In the finance office.
- About two hundred dollars.
= Hỏi When → hạn chót.

@f6_p2_10 p=2 d=2 t=office u=TEST
> W UK: Can I borrow your heavy-duty stapler for a minute?
? _ | listening.request |
* Sure, here you go.
- It's a staple food.
- In about a minute.
= Đồng ý cho mượn.

@f6_p2_11 p=2 d=2 t=marketing u=TEST
> M UK: Which magazine are we advertising in?
? _ | listening.wh_question | wrong_wh
* Business Weekly.
- Next month's issue.
- A full-page ad.
= Hỏi Which → tên tạp chí.

@f6_p2_12 p=2 d=3 t=transportation u=TEST
> W US: Isn't there a faster way to get to the airport?
? _ | listening.negative_question |
* The express train takes twenty minutes.
- My flight was delayed.
- I usually walk fast.
= Gợi ý cách đi nhanh hơn.

@f6_p2_13 p=2 d=3 t=hr u=TEST
> M AU: How did the job interview go?
? _ | listening.wh_question | wrong_wh
* Better than I expected.
- On the fifth floor.
- I'll go by bus.
= Hỏi How → kết quả/đánh giá.

@f6_p2_14 p=2 d=3 t=office u=TEST
> W AU: Why don't we finish this report tomorrow morning?
? _ | listening.suggestion |
* But it's due tonight.
- Because I'm tired.
- I reported it yesterday.
= Phản đối vì hạn là tối nay.

@f6_p2_15 p=2 d=3 t=retail u=TEST
> M CA: What's the return policy for sale items?
? _ | listening.wh_question | wrong_wh
* They can't be returned.
- Up to seventy percent off.
- On the back shelf.
= Hỏi chính sách → không được trả.

@f6_p2_16 p=2 d=3 t=events u=TEST
> W CA: The keynote speaker has arrived, hasn't she?
? _ | listening.tag_question |
* She's in the green room now.
- The keynote was excellent.
- A speaker system.
= Xác nhận gián tiếp.

@f6_p2_17 p=2 d=3 t=travel u=TEST
> M UK: Would you rather fly or take the train to Paris?
? _ | listening.choice |
* The train is more relaxing.
- I'd rather not.
- Paris in the spring.
= Chọn tàu.

@f6_p2_18 p=2 d=3 t=manufacturing u=TEST
> W UK: How long has this machine been out of order?
? _ | listening.wh_question | wrong_wh
* Since Tuesday afternoon.
- It needs a new part.
- In the order form.
= Hỏi How long → khoảng thời gian.

@f6_p2_19 p=2 d=3 t=office u=TEST
> M AU: Could you remind me about the budget meeting later today?
? _ | listening.request |
* I'll send you a message at two.
- I remember the meeting.
- It was later than usual.
= Đồng ý nhắc.

@f6_p2_20 p=2 d=4 t=finance u=TEST
> W US: Why are we changing banks?
? _ | listening.wh_question | indirect
* The new one has lower fees.
- At the branch on Main Street.
- I'll change my shirt.
= Lý do: phí thấp hơn.

@f6_p2_21 p=2 d=4 t=office u=TEST
> M CA: The new interns start on Monday.
? _ | listening.statement |
* Do they have desks yet?
- They started a business.
- On Mondays and Fridays.
= Phản hồi bằng câu hỏi liên quan.

@f6_p2_22 p=2 d=4 t=hr u=TEST
> W CA: Hasn't the training schedule been posted?
? _ | listening.negative_question | indirect
* Check the staff intranet.
- The train is on time.
- Yes, I posted a letter.
= Gián tiếp: đã đăng trên intranet.

@f6_p2_23 p=2 d=4 t=marketing u=TEST
> M UK: Who designed the new packaging?
? _ | listening.wh_question | indirect
* We hired an outside agency.
- It's made of recycled paper.
- It arrives in boxes.
= Gián tiếp: thuê công ty ngoài.

@f6_p2_24 p=2 d=4 t=events u=TEST
> W AU: Are you presenting at the conference in June?
? _ | listening.yes_no | indirect
* I'm still waiting to hear back.
- It's a nice present.
- The conference room is booked.
= Gián tiếp: chưa có phản hồi.

@f6_p2_25 p=2 d=4 t=office u=TEST
> M AU: Let's order new chairs for the break room.
? _ | listening.suggestion |
* The old ones are fine, aren't they?
- I ordered a sandwich.
- It's a short break.
= Phản hồi phản đối nhẹ.

// Part 3 — 13 conversations
@f6_p3_01 p=3 d=3 t=office u=TEST
> W CA: Hi, Paul. Are you using the large conference room this afternoon?
> M US: Yes, I have a meeting with the design team from two to four. Why?
> W CA: A client is visiting at three, and the small room is too crowded for six people.
> M US: We could finish by three if we skip the coffee break. I'll let my team know.
? What does the woman ask the man about? | listening.detail |
* His plans for a room
- The time of a client visit
- The size of the design team
- The location of a coffee break
= "Are you using the large conference room this afternoon?"
? Why does the woman need the room? | listening.reason | word_repeat
* The other room cannot fit a group of visitors.
- She is meeting the design team at two.
- Her office is being redecorated.
- She wants to hold a coffee break there.
= Khách đến lúc 3 giờ, phòng nhỏ chật cho 6 người. B lặp "design team" — đó là cuộc họp của anh.
? What does the man offer to do? | listening.offer | word_repeat
* Shorten his meeting
- Skip the client meeting
- Move his team to the small room
- Start his meeting at three
= Bỏ giờ nghỉ cà phê để xong lúc 3 giờ. D lặp "three".

@f6_p3_02 p=3 d=2 t=retail u=TEST
> M AU: Hello, I'm calling about the coffee table I ordered from your website. The tracking says it was delivered, but I didn't receive it.
> W UK: I'm sorry about that. Can I have your order number?
> M AU: It's 88213.
> W UK: Thank you. It looks like it was left with your building manager. Could you check with him?
? Why is the man calling? | listening.purpose |
* An order has not been received.
- He wants to return a table.
- He was charged the wrong amount.
- He wants to change his address.
= Không nhận được hàng.
? What does the woman ask for? | listening.request |
* An order number
- A phone number
- A receipt
- A credit card number
= Số đơn hàng.
? What does the woman suggest? | listening.suggestion |
* Checking with a building manager
- Waiting another day
- Ordering a new table
- Visiting the store
= Hỏi quản lý tòa nhà.

@f6_p3_03 p=3 d=2 t=hr u=TEST
> W US: Hi, Carlos. I heard you're moving to the Singapore office next month. Congratulations!
> M CA: Thanks! I'm excited, but there's a lot to organize. I still need to find an apartment.
> W US: The company has a relocation service. They helped me when I moved here from London.
> M CA: That's great. I'll contact them today.
? What will the man do next month? | listening.detail |
* Transfer to another office
- Start a new company
- Go on vacation
- Retire
= Chuyển sang văn phòng Singapore.
? What does the man still need to do? | listening.problem |
* Find a place to live
- Get a passport
- Learn a language
- Hire a replacement
= Tìm căn hộ.
? How does the woman help the man? | listening.suggestion |
* She recommends a company service.
- She offers her apartment.
- She introduces a real estate agent.
- She gives him a map.
= Gợi ý dịch vụ hỗ trợ chuyển chỗ ở.

@f6_p3_04r p=3 d=3 t=dining u=TEST
> M1 CA: Sofia, Marco, thanks for staying late. We need to decide what to do about the lunch menu.
> W US: Sales of the pasta dishes have dropped since we raised the prices in March.
> M2 UK: We could make the portions a little smaller and go back to the old prices.
> M1 CA: Hmm. Customers always comment on our generous portions in online reviews.
> W US: Then maybe we could offer a lunch set with a drink included instead.
> M1 CA: Let's try that for a month and see what happens.
? Who most likely are the speakers? | listening.speaker_identity |
* Restaurant staff
- Food critics
- Farmers
- Delivery drivers
= Bàn về thực đơn trưa, giá món mì, khẩu phần → nhân viên nhà hàng.
? What problem does the woman mention? | listening.problem |
* Sales of some dishes have fallen.
- A supplier raised its prices.
- Customers posted negative reviews.
- The restaurant is short of staff.
= "Sales of the pasta dishes have dropped since we raised the prices".
? Why does the man say, "Customers always comment on our generous portions in online reviews"? | listening.implied_meaning | d=5
* To reject a suggestion
- To praise the kitchen staff
- To ask for more reviews
- To explain a price increase
= Đáp lại đề xuất giảm khẩu phần → khẩu phần lớn là điểm khách thích nên không nên giảm.
~ portion, lunch set, review

@f6_p3_05 p=3 d=3 t=technology u=TEST
> W CA: Hi, Tim. The website has been down for about an hour. Customers can't place orders.
> M AU: I know. Our hosting company is having technical problems. They said it should be fixed by noon.
> W CA: That's a lot of lost sales. Should we tell our customers?
> M AU: Yes. Let's post a message on our social media accounts explaining the situation.
? What problem are the speakers discussing? | listening.problem |
* A website is not working.
- A shipment is late.
- A product is sold out.
- A computer was stolen.
= Website bị sập.
? What does the man say about the hosting company? | listening.detail |
* It expects to fix the problem soon.
- It has lost some data.
- It will refund the fees.
- It has gone out of business.
= Sửa xong trước trưa.
? What will the speakers do? | listening.next_action |
* Post an update online
- Call each customer
- Change hosting companies
- Offer a discount
= Đăng thông báo trên mạng xã hội.

@f6_p3_06 p=3 d=3 t=travel u=TEST
> M US: Good morning. I have a reservation for a rental car under the name Jacobs.
> W UK: Yes, Mr. Jacobs. A compact car for five days. Would you like to add insurance?
> M US: I think my credit card covers that.
> W UK: Okay. Just sign here, please. The car is in space twelve in the parking garage across the street.
? Where does the conversation most likely take place? | listening.location |
* At a car rental office
- At a hotel
- At a parking garage
- At a bank
= Thuê xe.
? What does the man say about insurance? | listening.detail |
* He may already have coverage.
- It is too expensive.
- He wants the most complete option.
- He purchased it online.
= Thẻ tín dụng đã bao gồm.
? Where is the car? | listening.detail |
* In a parking garage
- In front of the building
- At the airport
- At a gas station
= Bãi đỗ bên kia đường.

@f6_p3_07 p=3 d=4 t=finance u=TEST
> W AU: Greg, I just looked at the invoice from Brightway Printing. They charged us for five hundred brochures, but we only received three hundred.
> M CA: That's strange. Maybe the rest is being delivered separately.
> W AU: I don't think so. The delivery note says the order was complete.
> M CA: Then I'll call them this afternoon and ask them to correct the invoice.
? What problem does the woman mention? | listening.problem | word_repeat
* A bill does not match an order received.
- Some brochures were delivered damaged.
- Five hundred brochures are missing.
- A delivery note was lost.
= Tính tiền 500 nhưng chỉ nhận 300. C sai số lượng thiếu (200).
? Why does the woman disagree with the man's first idea? | listening.reason | rejected_option
* A document shows nothing else is coming.
- The printer has closed for the day.
- The invoice has already been paid.
- The brochures were printed incorrectly.
= "The delivery note says the order was complete."
? What will the man do this afternoon? | listening.next_action |
* Request a revised bill
- Order two hundred more brochures
- Pick up the missing brochures
- Pay the printing company
= Gọi Brightway yêu cầu sửa hoá đơn.

@f6_p3_08r p=3 d=4 t=events u=TEST
> W1 UK: Okay, the job fair is next Thursday. Kevin, how many companies have signed up?
> M US: Thirty-two so far. That's eight more than last year.
> W2 CA: That's great, but the gym only has room for about thirty booths.
> M US: We could put some tables in the hallway outside.
> W1 UK: The fire department told us last year to keep the hallways clear.
> W2 CA: What about the cafeteria next door? It's closed in the afternoon anyway.
> M US: Good thinking. I'll call the facilities manager to check.
? What event are the speakers organizing? | listening.main_idea |
* A job fair
- A sports competition
- A fire safety course
- A company lunch
= "the job fair is next Thursday".
? Why does the woman say, "The fire department told us last year to keep the hallways clear"? | listening.implied_meaning | d=5
* To indicate that a suggestion is not possible
- To recommend inviting firefighters
- To explain why an event was cancelled
- To report a recent inspection result
= Đáp lại ý đặt bàn ngoài hành lang: sở cứu hỏa yêu cầu để trống hành lang → không làm được.
? What will the man do next? | listening.next_action |
* Contact a manager
- Remove some booths
- Cancel some registrations
- Visit the fire department
= "I'll call the facilities manager to check".
~ booth, sign up, facilities

@f6_p3_09 p=3 d=4 t=manufacturing u=TEST
> W CA: Hi, Omar. The quality control team found scratches on some of the phone cases from yesterday's production.
> M AU: How many?
> W CA: About two hundred out of five thousand. We think one of the molding machines needs cleaning.
> M AU: Okay. Let's stop that machine and have maintenance clean it before the next shift. Also, set those cases aside for inspection.
? What problem is being discussed? | listening.problem |
* Some products are damaged.
- A shipment is missing.
- A machine is too slow.
- Workers are absent.
= Ốp điện thoại bị trầy.
? What does the woman think is the cause? | listening.reason |
* A machine is dirty.
- A worker made a mistake.
- The materials were poor quality.
- The design has changed.
= Máy ép khuôn cần vệ sinh.
? What does the man ask the woman to do? | listening.request |
* Separate some items
- Call the client
- Order new materials
- Train new workers
= Để riêng các ốp để kiểm tra.

@f6_p3_10 p=3 d=4 t=office u=TEST
> M US: Thanks for joining me, Helen and Victor. I've received a lot of complaints that the office is too cold.
> W CA: Yes, the heating system seems to turn off in the afternoon.
> M AU: The building manager said a new thermostat is being installed next week.
> M US: Good. Until then, Victor, can you buy a few portable heaters for the staff?
> M AU: Sure, I'll pick some up after lunch.
? What problem are the speakers discussing? | listening.problem |
* The workplace temperature is uncomfortable.
- A thermostat was installed incorrectly.
- Some heaters have stopped working.
- The building manager cannot be reached.
= Văn phòng quá lạnh, máy sưởi tắt buổi chiều.
? According to the woman, when does the problem happen? | listening.detail | time_shift
* Later in the day
- Early in the morning
- Only on weekends
- Next week
= "turn off in the afternoon". D là lúc lắp bộ điều nhiệt.
? What will Victor do after lunch? | listening.next_action | word_repeat
* Purchase some temporary equipment
- Install a new thermostat
- Call the building manager
- Collect complaints from staff
= Mua máy sưởi di động. B sẽ do bên quản lý toà nhà làm tuần sau.

@f6_p3_11 p=3 d=4 t=transportation u=TEST
g: Shuttle Schedule — Hotel to Airport
g| Departure | Arrival at Airport
g| 5:30 A.M. | 6:10 A.M.
g| 7:00 A.M. | 7:40 A.M.
g| 8:30 A.M. | 9:10 A.M.
g| 10:00 A.M. | 10:40 A.M.
> W UK: Excuse me, I'm checking out tomorrow. My flight leaves at ten thirty, and I need to be at the airport two hours before.
> M CA: Then you should take the shuttle that gets you there by eight thirty at the latest.
> W UK: Okay. Can I reserve a seat now?
> M CA: Of course. And I can arrange a wake-up call for you if you'd like.
? Why does the woman need to go to the airport? | listening.purpose |
* To catch a flight
- To meet a colleague
- To pick up luggage
- To return a car
= Chuyến bay 10:30.
? Look at the graphic. What time will the woman most likely leave the hotel? | listening.graphic | d=4
* 7:00 A.M.
- 5:30 A.M.
- 8:30 A.M.
- 10:00 A.M.
= Đến sân bay trước 8:30 → chuyến 7:00.
? What does the man offer? | listening.offer |
* A wake-up call
- A free breakfast
- A taxi ride
- A late checkout
= Gọi báo thức.

@f6_p3_12r p=3 d=4 t=media u=TEST
g: Podcast Episodes — This Month
g| Week | Guest | Topic
g| 1 | Laura Diaz | Starting a business
g| 2 | Ken Ito | Online marketing
g| 3 | Ruth Okafor | Hiring your first employee
g| 4 | Sam Patel | Business taxes
> M AU: Jenny, we've got a problem with the podcast. One of our guests just cancelled. He's flying to Tokyo to open a new branch.
> W US: Which week was he scheduled for?
> M AU: The one about marketing. Could you ask your friend from the design agency to fill in? She gives great talks about social media.
> W US: I'll call her this afternoon. If she can't do it, we can repeat an earlier episode that week.
? What problem does the man report? | listening.problem |
* A guest cancelled.
- A recording was lost.
- A sponsor withdrew.
- A flight was delayed.
= "One of our guests just cancelled".
? Look at the graphic. Who cancelled? | listening.graphic | d=4
* Ken Ito
- Laura Diaz
- Ruth Okafor
- Sam Patel
= Khách mời của tập về marketing → tuần 2, Ken Ito.
? What does the woman say she will do? | listening.next_action |
* Call a friend
- Fly to Tokyo
- Write a social media post
- Cancel an episode
= "I'll call her this afternoon".
~ podcast, episode, fill in

@f6_p3_13r p=3 d=5 t=retail u=TEST
g: Store Directory — Level 2
g| Store | Category
g| Bloom & Co. | Flowers and gifts
g| Page Turner | Books and stationery
g| Spark | Electronics
g| Trail Mark | Outdoor clothing
> W CA: Excuse me, I'm looking for a present for a colleague who's retiring. She loves hiking.
> M UK: There's a store on this level that sells hiking jackets and boots, but those might be hard to size for a gift.
> W CA: That's true. Actually, she also told me she wants to write about her travels.
> M UK: Then you could get her a nice notebook and a pen. The store at the end of this hallway has a good selection, and they gift-wrap for free.
? Why is the woman buying a present? | listening.reason |
* A colleague is retiring.
- A friend is getting married.
- She is going hiking.
- A coworker got promoted.
= "a present for a colleague who's retiring".
? Look at the graphic. Which store does the man recommend? | listening.graphic | d=5
* Page Turner
- Bloom & Co.
- Spark
- Trail Mark
= Gợi ý mua sổ tay và bút → cửa hàng sách và văn phòng phẩm Page Turner.
? What does the man say about the store? | listening.detail |
* It wraps gifts at no cost.
- It is having a sale.
- It closes early today.
- It is on another level.
= "they gift-wrap for free".
~ retire, gift-wrap, directory

// Part 4 — 10 talks
@f6_p4_01 p=4 d=2 t=transportation u=TEST
> W UK: Good morning, passengers. This is an announcement for the 8:05 bus to Lakeview. Due to road construction on Highway 12, the bus will take a different route today and will not stop at Pine Hill. Passengers going to Pine Hill should take the number 7 bus, which leaves from gate C in ten minutes.
? What is the purpose of the announcement? | listening.purpose |
* To announce a route change
- To report a cancellation
- To introduce a new service
- To explain ticket prices
= Đổi lộ trình.
? Why is the change being made? | listening.reason |
* There is road work.
- A driver is sick.
- The weather is bad.
- A bus broke down.
= Thi công đường cao tốc.
? What should passengers going to Pine Hill do? | listening.request |
* Take a different bus
- Wait for the next train
- Buy a new ticket
- Call a taxi
= Đi xe số 7.

@f6_p4_02 p=4 d=3 t=retail u=TEST
> M CA: Hi, this is Robert from Corner Hardware. I'm returning your call about the paint you ordered. The color you chose, Ocean Blue, is temporarily out of stock. We expect a new shipment on Thursday. If you need it sooner, we have a similar color called Sky Mist in stock. Please let me know which you prefer.
? Why is the speaker calling? | listening.purpose |
* To explain that an order cannot be filled right away
- To confirm that some paint was delivered
- To advertise a new color
- To ask the listener to pay for an order
= Ocean Blue tạm hết hàng.
? What does the speaker say about Thursday? | listening.detail | time_shift
* More stock is expected then.
- The store will be closed.
- The listener's order will be canceled.
- A sale will begin.
= "We expect a new shipment on Thursday."
? What does the speaker suggest if the listener cannot wait? | listening.suggestion | word_repeat
* Choose a comparable product
- Order Ocean Blue online
- Visit another hardware store
- Mix two colors of paint
= Màu Sky Mist có sẵn, tương tự.

@f6_p4_03r p=4 d=3 t=events u=TEST
> M US: Good evening, and thank you for coming to the opening night of the Riverside Jazz Series. Before the music starts, a few quick notes. Tonight's concert will run for about two hours, with a short break at eight thirty. Drinks are available in the lobby during the break. And to those of you sitting in the back rows, don't worry. The sound system in this hall was replaced last summer. Finally, please switch off your phones. Recording is not allowed during the performance.
? What is being introduced? | listening.main_idea |
* A music series
- A sound equipment sale
- A theater renovation
- A recording studio
= "the opening night of the Riverside Jazz Series".
? Why does the speaker say, "The sound system in this hall was replaced last summer"? | listening.implied_meaning | d=4
* To assure listeners that they will hear well
- To explain why tickets are expensive
- To apologize for a technical problem
- To ask listeners to move forward
= Nói với người ngồi hàng sau "đừng lo" → hệ thống âm thanh mới nên ở đâu cũng nghe rõ.
? What are listeners asked to do? | listening.request |
* Turn off their phones
- Buy drinks before the concert
- Sit in the front rows
- Record the performance
= "please switch off your phones".
~ lobby, performance, switch off

@f6_p4_04 p=4 d=3 t=office u=TEST
> M UK: Hi, everyone. I want to update you on the new time-tracking system. Starting Monday, all employees will record their working hours using a mobile app instead of paper timesheets. The app is easy to use, but we'll hold a short training session on Friday at two o'clock. Please download the app before the session so you can practice.
? What is the talk mainly about? | listening.main_idea |
* A new time-tracking method
- A change in working hours
- A new mobile phone policy
- A schedule for holidays
= Hệ thống chấm công mới.
? When will the training take place? | listening.detail |
* On Friday
- On Monday
- On Wednesday
- Next month
= Thứ Sáu lúc hai giờ.
? What are listeners asked to do? | listening.request |
* Download an app
- Submit their timesheets
- Sign up for training
- Bring a laptop
= Tải ứng dụng.

@f6_p4_05r p=4 d=3 t=media u=TEST
> W CA: And now for the local news. The city's new bike-sharing program has been a big success since it launched in April. More than twelve thousand people have signed up, nearly double the number the city expected. Some residents have complained that it's hard to find a bike near the train station in the morning. Well, the city has heard them. Starting next week, fifty more bikes will be placed at the station. Members can also now reserve a bike up to thirty minutes in advance using the app.
? What is the report mainly about? | listening.main_idea |
* A bike-sharing program
- A new train station
- A road repair project
- A cycling competition
= "The city's new bike-sharing program has been a big success".
? What does the speaker imply when she says, "Well, the city has heard them"? | listening.implied_meaning | d=5
* The city is responding to complaints.
- The city has received too many calls.
- Residents should speak more quietly.
- The program will be stopped.
= Sau lời than phiền khó tìm xe ở ga → thành phố đã lắng nghe và thêm 50 xe.
? What can members now do with the app? | listening.detail |
* Reserve a bike in advance
- Pay for train tickets
- Report a damaged bike
- Find bike repair shops
= "Members can also now reserve a bike up to thirty minutes in advance using the app".
~ launch, sign up, reserve

@f6_p4_06 p=4 d=3 t=hr u=TEST
> M AU: Hello, Ms. Turner. This is Brian Lee from Apex Consulting. Thank you for interviewing with us last week. We were very impressed, and we'd like to invite you back for a second interview with our company director. Are you available next Tuesday or Wednesday morning? Please call me at 555-0145 to arrange a time.
? Why is the speaker calling? | listening.purpose |
* To invite someone to another interview
- To offer a job
- To cancel an appointment
- To request a document
= Mời phỏng vấn vòng hai.
? Who will Ms. Turner meet? | listening.detail |
* A company director
- A human resources assistant
- A client
- A new employee
= Giám đốc công ty.
? What is Ms. Turner asked to do? | listening.request |
* Call back to schedule a time
- Send a reference
- Complete a test
- Visit the website
= Gọi lại hẹn giờ.

@f6_p4_07r p=4 d=4 t=retail u=TEST
> M UK: Hi, Ms. Tanaka. This is Alan from Burke Furniture. I'm calling about the sofa you ordered last month. The manufacturer has told us that the green fabric you chose is no longer available. I know that's disappointing. However, they're offering the same sofa in dark blue at no extra cost, or we can give you a full refund. Actually, we have the blue one on display in our store right now, so you're welcome to come and see it. Please call me back at 555-0172 to let me know what you'd like to do.
? Why is the speaker calling? | listening.purpose |
* To report a problem with an order
- To confirm a delivery time
- To advertise a sale
- To request a payment
= Vải xanh lá khách chọn không còn → vấn đề với đơn hàng sofa.
? Why does the speaker say, "we have the blue one on display in our store right now"? | listening.implied_meaning | d=5
* To encourage the listener to look at an alternative
- To explain why the store is busy
- To announce a new product line
- To apologize for a late delivery
= Mời khách ghé xem mẫu màu xanh dương đang trưng bày → khuyến khích cân nhắc phương án thay thế.
? What does the speaker ask the listener to do? | listening.request |
* Return his call
- Visit the factory
- Choose another store
- Send a photo of her living room
= "Please call me back at 555-0172".
~ fabric, at no extra cost, on display

@f6_p4_08 p=4 d=4 t=construction u=TEST
> M US: Good morning, everyone. Before we start work today, a quick reminder. The concrete for the second floor will be delivered at ten o'clock. We need all workers in that area to wear helmets and safety boots at all times. Also, the city inspector will visit at two o'clock this afternoon, so please keep the site clean and organized.
? Who most likely is the speaker? | listening.speaker_identity |
* A site supervisor
- A city inspector
- A concrete supplier
- A safety equipment seller
= Nhắc nhở công nhân trước giờ làm.
? What will happen at ten o'clock? | listening.detail | word_repeat
* A building material will arrive.
- The inspector will visit.
- Workers will receive helmets.
- Work on the second floor will be completed.
= Giao bê tông lúc 10 giờ. B là 2 giờ chiều.
? Why are the listeners asked to keep the site clean? | listening.reason |
* An official will be coming.
- A client is visiting.
- Concrete is being poured.
- A photographer will take pictures.
= Thanh tra thành phố đến lúc 2 giờ.

@f6_p4_09r p=4 d=4 t=finance u=TEST
g: Savings Accounts
g| Account | Interest rate | Minimum balance
g| Starter | 1.5% | $0
g| Growth | 2.8% | $1,000
g| Select | 3.6% | $10,000
g| Elite | 4.2% | $50,000
> W US: Welcome to this week's episode of Money Matters. A listener named Paul wrote to us with a question. He's saving to buy a car and has about five thousand dollars in his savings account. He wants to know whether he's getting a good rate. Paul, based on your balance, you should be in the second account on this list from Coast Bank. If you can save another five thousand, though, you'd move up to the next level. Next, we'll look at ways to cut your monthly expenses.
? Why did the listener contact the show? | listening.reason |
* To ask about a savings account
- To complain about a bank
- To sell a car
- To apply for a loan
= Paul hỏi lãi suất tài khoản tiết kiệm của mình có tốt không.
? Look at the graphic. What interest rate is the listener most likely receiving? | listening.graphic | d=4
* 2.8%
- 1.5%
- 3.6%
- 4.2%
= Có khoảng $5,000 → tài khoản thứ hai, Growth → 2.8%.
? What will the speaker discuss next? | listening.next_action |
* Reducing monthly costs
- Buying a car
- Choosing a bank
- Paying taxes
= "Next, we'll look at ways to cut your monthly expenses".
~ balance, interest rate, expense

@f6_p4_10 p=4 d=4 t=travel u=TEST
g: City Walking Tour
g| Stop | Location
g| 1 | City Hall
g| 2 | Central Market
g| 3 | Old Harbor
g| 4 | Cathedral
> M CA: Good afternoon, and welcome to our city walking tour. My name is Ethan. Today we'll visit four famous places. However, the cathedral is closed this afternoon for a wedding, so we'll visit it first thing tomorrow on our morning tour instead. That means our last stop today will be the harbor, where you can enjoy a free boat ride.
? Who most likely is the speaker? | listening.speaker |
* A tour guide
- A boat captain
- A wedding planner
- A city official
= Hướng dẫn viên.
? Why is a stop being changed? | listening.reason |
* A building is closed for an event.
- The weather is bad.
- A bridge is under repair.
- The tour is running late.
= Nhà thờ đóng cửa vì đám cưới.
? Look at the graphic. Which stop will be the last one today? | listening.graphic | d=4
* Stop 3
- Stop 1
- Stop 2
- Stop 4
= Bến cảng cũ → Stop 3.
