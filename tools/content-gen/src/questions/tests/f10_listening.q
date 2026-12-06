// Full test 10 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f10_p1_01 p=1 d=1 t=office u=TEST img=f10_p1_01.jpg
img: A small potted plant in a basket sits on a windowsill. Through the window, a rooftop and a brick building can be seen.
? _ | listening.photo_state | person_absent
* A plant has been placed on a windowsill.
- A woman is watering a plant.
- A window is being cleaned.
- Some flowers are being planted.
= Không có người → loại câu hành động. Chậu cây đặt trên bậu cửa sổ.
~ windowsill, potted plant

@f10_p1_02 p=1 d=1 t=transportation u=TEST img=f10_p1_02.jpg
img: A taxi is parked at the curb of a street lined with trees. A man is standing on the sidewalk next to it. Other cars are parked farther down the street.
? _ | listening.photo_state |
* A vehicle is parked by the curb.
- A man is washing a taxi.
- Some trees are being cut down.
- Passengers are crossing the street.
= Taxi đậu sát lề đường. Người đàn ông chỉ đứng, không rửa xe; không ai qua đường.
~ curb, sidewalk

@f10_p1_03 p=1 d=2 t=dining u=TEST img=f10_p1_03.jpg
img: A café has leather chairs around a low table with magazines on it. Shelves of products line the back wall. No one is in the café.
? _ | listening.photo_state | person_absent
* Some magazines have been left on a table.
- A customer is reading a magazine.
- A server is wiping a table.
- Some chairs are being stacked.
= Không có người → loại câu hành động. Tạp chí đã được để trên bàn.
~ magazine, leather chair

@f10_p1_04 p=1 d=2 t=retail u=TEST img=f10_p1_04.jpg
img: A gift shop on a street corner has a bright blue front with large windows. Goods are displayed in the windows, and the door is closed.
? _ | listening.photo_state | person_absent
* Some items are displayed in a shop window.
- A shopkeeper is painting a storefront.
- Some people are entering a shop.
- A sign is being taken down.
= Không có người. Hàng hóa được trưng bày ở cửa sổ (trạng thái).
~ storefront, display

@f10_p1_05 p=1 d=3 t=outdoors u=TEST img=f10_p1_05.jpg
img: A wooden picnic table with benches stands on the grass near a road. Trees with fresh green leaves are behind it. No one is there.
? _ | listening.photo_state | person_absent
* A picnic table has been placed on the grass.
- Some people are having a picnic.
- Some grass is being mowed.
- A bench is being repaired.
= Không có người → loại câu hành động. Bàn picnic đặt trên bãi cỏ.
~ picnic table, bench

@f10_p1_06 p=1 d=3 t=manufacturing u=TEST img=f10_p1_06.jpg
img: In a large workshop, a worker in overalls is standing beside a tall saw machine, cutting a long wooden beam. Lumber is stacked on the floor.
? _ | listening.photo_action | related_object
* A worker is operating a machine.
- A worker is stacking some lumber.
- A worker is sweeping the floor.
- A machine is being delivered.
= Công nhân đang vận hành máy cưa. Gỗ chất sẵn trên sàn, không ai đang xếp.
~ operate, lumber

// Part 2 — 25 question-response items
@f10_p2_01 p=2 d=1 t=office u=TEST
> M UK: Where did you put the receipts from the business trip?
? _ | listening.wh_question | wrong_wh
* In the blue envelope on your desk.
- Last Thursday.
- About three hundred dollars.
= Hỏi Where → nơi để.

@f10_p2_02 p=2 d=1 t=events u=TEST
> W CA: Who's speaking first at the opening session?
? _ | listening.wh_question | wrong_wh
* The company founder.
- In the main hall.
- At nine thirty.
= Hỏi Who.

@f10_p2_03 p=2 d=1 t=travel u=TEST
> M AU: How long does the bus ride to the beach take?
? _ | listening.wh_question | wrong_wh
* Around forty-five minutes.
- Bus number twelve.
- It's very crowded.
= Hỏi How long.

@f10_p2_04 p=2 d=1 t=retail u=TEST
> W US: Can I pay for these shoes with a gift card?
? _ | listening.yes_no |
* Yes, we accept them.
- They're very comfortable.
- A size eight, please.
= Trả lời Yes.

@f10_p2_05 p=2 d=2 t=hr u=TEST
> M CA: Why is the HR office closed this afternoon?
? _ | listening.wh_question | wrong_wh
* They're attending a seminar.
- On the second floor.
- Until five o'clock.
= Hỏi Why.

@f10_p2_06 p=2 d=2 t=finance u=TEST
> W AU: When will the new budget be finalized?
? _ | listening.wh_question | wrong_wh
* By the end of next week.
- About two million dollars.
- The finance director.
= Hỏi When.

@f10_p2_07 p=2 d=2 t=dining u=TEST
> M UK: Would you like to sit at the counter or at a table?
? _ | listening.choice |
* A table, please.
- Yes, I'd like to sit.
- It's very comfortable.
= Chọn một.

@f10_p2_08 p=2 d=2 t=office u=TEST
> W UK: The meeting room projector is making a strange noise.
? _ | listening.statement |
* Let's ask IT to look at it.
- The meeting was productive.
- It's a new room.
= Đề xuất giải pháp.

@f10_p2_09 p=2 d=2 t=marketing u=TEST
> M AU: What's the theme of this year's ad campaign?
? _ | listening.wh_question | wrong_wh
* Healthy living.
- Starting in March.
- On television and radio.
= Hỏi chủ đề.

@f10_p2_10 p=2 d=2 t=technology u=TEST
> W CA: Could you send me the link to the shared document?
? _ | listening.request |
* I'll e-mail it right now.
- It's a long document.
- The link was broken last week.
= Đồng ý gửi.

@f10_p2_11 p=2 d=2 t=transportation u=TEST
> M CA: Which gate does the flight to Madrid leave from?
? _ | listening.wh_question | wrong_wh
* Gate twenty-two.
- At two fifteen.
- It's a direct flight.
= Hỏi Which → cổng.

@f10_p2_12 p=2 d=3 t=office u=TEST
> W US: Didn't the new interns start today?
? _ | listening.negative_question |
* They start tomorrow.
- I started a new job.
- Six interns in total.
= Đính chính ngày.

@f10_p2_13 p=2 d=3 t=retail u=TEST
> M UK: How often do you get new stock?
? _ | listening.wh_question | wrong_wh
* Twice a week.
- In the back room.
- From a supplier in Ohio.
= Hỏi How often.

@f10_p2_14 p=2 d=3 t=events u=TEST
> W AU: Why don't we invite the clients to the year-end party?
? _ | listening.suggestion |
* That's a nice way to thank them.
- Because the party is in December.
- I've invited my family.
= Đồng ý.

@f10_p2_15 p=2 d=3 t=hr u=TEST
> M CA: Who reviewed the job applications?
? _ | listening.wh_question | wrong_wh
* The hiring committee did.
- About forty applications.
- For the sales position.
= Hỏi Who.

@f10_p2_16 p=2 d=3 t=finance u=TEST
> W CA: The invoice was paid on time, wasn't it?
? _ | listening.tag_question |
* Yes, last Monday.
- About two thousand dollars.
- It's a new invoice.
= Xác nhận.

@f10_p2_17 p=2 d=3 t=office u=TEST
> M AU: Should we review the contract in my office or in yours?
? _ | listening.choice |
* Mine has more space.
- I'll meet him tomorrow.
- Yes, let's meet.
= Chọn một.

@f10_p2_18 p=2 d=3 t=travel u=TEST
> W UK: What's included in the tour price?
? _ | listening.wh_question | wrong_wh
* Lunch and admission fees.
- About two hours.
- It leaves at nine.
= Hỏi bao gồm gì.

@f10_p2_19 p=2 d=3 t=office u=TEST
> M UK: Would you mind taking notes at today's meeting?
? _ | listening.request |
* Not at all.
- The meeting was long.
- I left a note on your desk.
= Đồng ý.

@f10_p2_20 p=2 d=4 t=manufacturing u=TEST
> W US: Why was the shipment sent back?
? _ | listening.wh_question | indirect
* Some of the items were damaged.
- It was shipped by truck.
- To the warehouse in Dallas.
= Lý do.

@f10_p2_21 p=2 d=4 t=office u=TEST
> M CA: The client wants to move the meeting to Friday.
? _ | listening.statement |
* I'm free in the afternoon.
- The client is from Seoul.
- We moved last year.
= Phản hồi lịch trống.

@f10_p2_22 p=2 d=4 t=retail u=TEST
> W AU: Haven't the winter boots gone on sale yet?
? _ | listening.negative_question | indirect
* The sale starts next week.
- They're very warm.
- I bought them in winter.
= Đính chính thời gian.

@f10_p2_23 p=2 d=4 t=events u=TEST
> M UK: How many people are coming to the workshop?
? _ | listening.wh_question | indirect
* Registration closes tomorrow.
- In the training room.
- It's about leadership.
= Gián tiếp: chưa chốt.

@f10_p2_24 p=2 d=4 t=technology u=TEST
> W CA: Is the new software compatible with our computers?
? _ | listening.yes_no | indirect
* The IT team is testing it now.
- It's very expensive.
- I bought a new computer.
= Gián tiếp.

@f10_p2_25 p=2 d=4 t=office u=TEST
> M AU: Let's take a short break before the next presentation.
? _ | listening.suggestion |
* Good idea, I need some coffee.
- The presentation was clear.
- It broke last week.
= Đồng ý.

// Part 3 — 13 conversations
@f10_p3_01 p=3 d=3 t=office u=TEST
> W CA: Hi, Alan. Do you know where I can find extra staples? The supply cabinet is empty.
> M UK: The new supply order arrives tomorrow. But I have a box in my desk you can use.
> W CA: Thanks. I need to staple about fifty reports before the meeting.
> M UK: No problem. I'll bring it to you right now.
? What problem does the woman mention? | listening.problem | word_repeat
* Some office supplies have run out.
- A supply order arrived late.
- Fifty reports are missing.
- The meeting room is locked.
= Tủ đồ dùng hết ghim. B sai: đơn hàng mai mới tới, không phải trễ.
? Why does the man mention tomorrow? | listening.reason | time_shift
* More supplies will be delivered then.
- The meeting has been moved to tomorrow.
- He will be out of the office.
- The reports are due then.
= "The new supply order arrives tomorrow."
? What will the man do next? | listening.next_action | wrong_speaker
* Give the woman something from his desk
- Staple the reports for the woman
- Place a new supply order
- Go to the meeting early
= "I have a box in my desk ... I'll bring it to you right now." B là việc của cô.

@f10_p3_02 p=3 d=2 t=dining u=TEST
> M AU: Hi, I'd like to order a large coffee and a blueberry muffin, please.
> W US: I'm sorry, we just sold our last blueberry muffin. We have chocolate or banana.
> M AU: I'll try the banana one.
> W US: Sure. And since you're a rewards member, your coffee is free today.
? What does the man want to buy? | listening.detail |
* Coffee and a muffin
- Tea and a sandwich
- A salad
- A cake
= Cà phê và bánh muffin.
? What problem does the woman mention? | listening.problem |
* An item is sold out.
- The coffee machine is broken.
- The shop is closing.
- Prices have increased.
= Hết muffin việt quất.
? Why will the man get a free drink? | listening.reason |
* He is a rewards member.
- It is his birthday.
- There is a special event.
- His order was wrong.
= Thành viên thân thiết.

@f10_p3_03 p=3 d=2 t=transportation u=TEST
> W UK: Excuse me, is this the right platform for the train to Manchester?
> M CA: It was, but the platform was changed about ten minutes ago. It's now leaving from platform eight.
> W UK: Oh, thank you. Is it far?
> M CA: No, just go down the stairs and turn left. You have about five minutes.
? What is the woman trying to do? | listening.main_idea |
* Catch a train
- Buy a ticket
- Find a restroom
- Meet a friend
= Đi tàu đến Manchester.
? What does the man say about the train? | listening.detail |
* It will depart from a different platform.
- It has been canceled.
- It is delayed.
- It is full.
= Đổi sang sân ga 8.
? How much time does the woman have? | listening.detail |
* About five minutes
- About ten minutes
- About twenty minutes
- About one hour
= Khoảng 5 phút.

@f10_p3_04 p=3 d=4 t=hr u=TEST
> M UK: Hi, Stephanie. I'm putting together the schedule for next month's job fair. Can you staff our booth on Saturday morning?
> W AU: I'm sorry, I'll be at a conference in Boston that weekend.
> M UK: No problem. Do you know anyone in your department who might be available?
> W AU: Try asking Raymond. He mentioned he'd like to help with recruiting.
? What is the man doing? | listening.main_idea |
* Finding people to work at an event
- Registering for a conference in Boston
- Interviewing job applicants
- Planning a department meeting
= Lập lịch người trực gian hàng hội chợ việc làm.
? Why does the woman say, "I'll be at a conference in Boston that weekend"? | listening.implied_meaning | implied_meaning
* To decline a request
- To invite the man to Boston
- To ask for travel funding
- To suggest moving the job fair
= Từ chối trực gian hàng sáng thứ Bảy.
? What does the woman say about Raymond? | listening.detail | wrong_speaker
* He has shown interest in hiring activities.
- He organized last year's job fair.
- He will attend the Boston conference.
- He is the head of her department.
= "He mentioned he'd like to help with recruiting."

@f10_p3_05 p=3 d=3 t=retail u=TEST
> W US: Hi, I ordered a dining table from your store, and it arrived with a scratch on the top.
> M CA: I'm very sorry. We can send a technician to repair it, or we can replace the table.
> W US: How long would a replacement take?
> M CA: About two weeks. A repair could be done this Friday.
> W US: I'll go with the repair, then. I'm hosting a dinner next weekend.
? What problem does the woman report? | listening.problem |
* A product was damaged.
- A delivery was late.
- She was charged twice.
- An item was missing.
= Bàn bị trầy.
? What does the man offer? | listening.offer |
* A repair or replacement
- A full refund
- A discount on another item
- Free delivery
= Sửa hoặc đổi.
? Why does the woman choose the repair? | listening.reason |
* She needs the table soon.
- It is cheaper.
- She likes the table.
- The replacement is unavailable.
= Tổ chức tiệc tuần tới.

@f10_p3_06 p=3 d=3 t=technology u=TEST
> M AU: Jenny, the printer on the third floor keeps printing blank pages.
> W CA: The ink cartridge might be empty. Did you check it?
> M AU: I did. It's almost full.
> W CA: Then it may be a software problem. I'll restart the print server. Try again in ten minutes.
? What problem does the man mention? | listening.problem |
* A printer prints blank pages.
- A printer is out of paper.
- A computer won't start.
- A file was deleted.
= In ra trang trắng.
? What did the man already check? | listening.detail |
* The ink
- The paper
- The cable
- The power
= Hộp mực gần đầy.
? What will the woman do? | listening.next_action |
* Restart a server
- Order new ink
- Call a technician
- Replace the printer
= Khởi động lại máy chủ in.

@f10_p3_07 p=3 d=4 t=finance u=TEST
> W UK: Hello, I'm calling about my credit card statement. There's a charge of three hundred dollars from a hotel I've never stayed at.
> M US: I'm sorry to hear that. Can you tell me the date of the charge?
> W UK: It was March fifteenth.
> M US: Thank you. I'll open an investigation and cancel your card. You'll receive a new card within a week.
? Why is the woman calling? | listening.purpose | word_repeat
* To dispute a charge she does not recognize
- To complain about a hotel stay
- To pay her credit card bill
- To change the date of a reservation
= Phí 300 đô từ khách sạn cô chưa từng ở. B lặp "hotel" nhưng cô không ở đó.
? What information does the man request? | listening.request |
* When a transaction took place
- Where the woman is staying
- How much the woman paid
- The name of the hotel
= "Can you tell me the date of the charge?"
? What will the man do? | listening.next_action |
* Look into the problem and replace the card
- Refund three hundred dollars immediately
- Contact the hotel directly
- Send the woman a new statement
= Mở điều tra và huỷ thẻ, thẻ mới trong một tuần.

@f10_p3_08 p=3 d=4 t=events u=TEST
g: Conference Registration Fees
g| Registration Type | Fee
g| Early (before May 1) | $250
g| Regular | $350
g| Student | $150
g| One-day pass | $120
> M CA: Hi, Lisa. Have you registered for the marketing conference yet?
> W AU: Not yet. I only want to attend the second day, when the digital marketing sessions are held.
> M CA: Then you should get the cheapest option. It's perfect for you.
> W AU: Good idea. I'll register this afternoon.
? What event are the speakers discussing? | listening.main_idea |
* A conference
- A job fair
- A training course
- A product launch
= Hội nghị marketing.
? Look at the graphic. How much will the woman most likely pay? | listening.graphic | d=4
* $120
- $250
- $350
- $150
= Vé một ngày rẻ nhất phù hợp (sinh viên không áp dụng).
? Why does the woman want to attend only the second day? | listening.reason |
* She is interested in specific sessions.
- She has a meeting on the first day.
- She is traveling.
- The first day is full.
= Phiên digital marketing.

@f10_p3_09 p=3 d=4 t=manufacturing u=TEST
> W US: Paul, I just heard from the supplier. The glass bottles we ordered will be delayed by a week.
> M UK: That's a problem. We need them to fill the juice order for the supermarket chain.
> W US: Should I contact another supplier?
> M UK: Yes, please. Even if it costs a little more, we can't miss this delivery.
? What problem is being discussed? | listening.problem |
* A supply delay
- A machine breakdown
- A customer complaint
- A staff shortage
= Chai thủy tinh giao trễ.
? What product does the company most likely make? | listening.inference |
* Juice
- Glass
- Furniture
- Clothing
= Đơn hàng nước ép.
? What does the man ask the woman to do? | listening.request |
* Contact another supplier
- Cancel the order
- Call the supermarket
- Raise the price
= Liên hệ nhà cung cấp khác.

@f10_p3_10 p=3 d=4 t=office u=TEST
> M AU: Thanks for joining me, Rachel and Sam. Our team has been asked to plan the company's twentieth anniversary celebration.
> W CA: That's exciting! Do we have a budget yet?
> M AU: Yes, fifteen thousand dollars. And it'll be in October.
> M US: I can start looking for venues this week.
> W CA: And I'll put together a guest list.
? What are the speakers planning? | listening.main_idea | word_repeat
* A celebration of a company milestone
- A twentieth birthday party
- A conference in October
- A fund-raising event
= Kỷ niệm 20 năm thành lập công ty. B lặp "twentieth" sai nghĩa.
? What does the woman ask about? | listening.detail |
* The amount of money available
- The date of the event
- The number of guests
- The location of the event
= "Do we have a budget yet?"
? What will Sam do this week? | listening.next_action | wrong_speaker
* Search for a place to hold the event
- Prepare a list of guests
- Set the budget
- Send invitations
= Sam (M US) tìm địa điểm; Rachel (W CA) làm danh sách khách.

@f10_p3_11 p=3 d=4 t=travel u=TEST
g: Car Rental Options
g| Car Type | Daily Rate
g| Economy | $35
g| Compact | $45
g| Midsize | $60
g| SUV | $85
> W CA: Hi, I need to rent a car for three days. I'll be driving with four colleagues and some luggage.
> M AU: Then you'll need something larger than a compact. A midsize car fits five people, but the luggage might not fit.
> W CA: We each have a large suitcase.
> M AU: In that case, I'd recommend the most spacious option.
? How many people will travel? | listening.detail |
* Five
- Three
- Four
- Six
= Bà ấy và bốn đồng nghiệp.
? Look at the graphic. What daily rate will the woman most likely pay? | listening.graphic | d=4
* $85
- $35
- $45
- $60
= Rộng nhất là SUV.
? What concern does the man mention? | listening.problem |
* Luggage space
- Fuel costs
- Parking fees
- Insurance
= Hành lý có thể không vừa.

@f10_p3_12 p=3 d=3 t=media u=TEST
> M US: Hi, Chloe. Did you finish the article about the new city park?
> W UK: Almost. I just need a quote from the mayor.
> M US: Her office said she's available for a phone interview tomorrow morning.
> W UK: Great. I'll call her at nine and finish the article by noon.
? What is the woman writing? | listening.main_idea |
* A news article
- A speech
- A press release
- A book review
= Bài báo về công viên.
? What does the woman still need? | listening.detail |
* A quote
- A photo
- A map
- An editor's approval
= Câu trích dẫn của thị trưởng.
? When will the woman call the mayor? | listening.detail |
* Tomorrow morning
- This afternoon
- Tonight
- Next week
= 9 giờ sáng mai.

@f10_p3_13 p=3 d=4 t=retail u=TEST
> W AU: Hi, Marco. Our online orders have doubled since we launched the new website.
> M CA: That's great, but we're having trouble packing them all on time.
> W AU: Maybe we should hire some part-time workers for the warehouse.
> M CA: Good idea. I'll post a job ad this afternoon.
? What has happened since the new website launched? | listening.detail |
* Online orders have increased.
- Customer complaints have increased.
- Prices have dropped.
- The store has closed.
= Đơn hàng tăng gấp đôi.
? What problem does the man mention? | listening.problem |
* Orders are not being packed fast enough.
- The website is slow.
- Products are out of stock.
- Deliveries are lost.
= Khó đóng gói kịp.
? What will the man do this afternoon? | listening.next_action |
* Post a job advertisement
- Fix the website
- Order supplies
- Call customers
= Đăng tin tuyển dụng.

// Part 4 — 10 talks
@f10_p4_01 p=4 d=2 t=transportation u=TEST
> W US: Attention, all passengers. The 3:15 bus to Springfield will depart from bay twelve instead of bay seven today due to maintenance work. The bus will leave on time. Passengers with large luggage should check it in at the ticket counter at least fifteen minutes before departure.
? What is the purpose of the announcement? | listening.purpose |
* To announce a departure location change
- To report a delay
- To introduce a new route
- To explain ticket prices
= Đổi bến khởi hành.
? Why is the change being made? | listening.reason |
* Because of maintenance work
- Because of bad weather
- Because of heavy traffic
- Because of a driver shortage
= Bảo trì.
? What should passengers with large luggage do? | listening.request |
* Check it in early
- Take a different bus
- Pay a fee
- Carry it on board
= Gửi hành lý trước 15 phút.

@f10_p4_02 p=4 d=3 t=office u=TEST
> M UK: Hi, Andrea, this is Victor from the marketing team. I'm calling about the client presentation on Thursday. The client asked if we could include some sales figures from last year. Could you send me those numbers by Wednesday afternoon? That way I'll have time to add them to the slides. Thanks.
? Why is the speaker calling? | listening.purpose |
* To ask a colleague for some data
- To cancel a client presentation
- To invite a colleague to a meeting
- To report last year's sales
= Xin số liệu doanh số năm ngoái.
? Why does the speaker need the information by Wednesday? | listening.reason | time_shift
* So he can update a presentation in time
- Because the client will visit on Wednesday
- Because the sales report is due then
- So he can send it to the client before Thursday
= "That way I'll have time to add them to the slides." Thuyết trình thứ Năm.
? Who asked for the additional information? | listening.detail | wrong_speaker
* A client
- The speaker's manager
- The marketing team
- Andrea
= "The client asked if we could include some sales figures".

@f10_p4_03 p=4 d=3 t=events u=TEST
> W CA: Good evening, and welcome to the Hillside Theater's production of "The Summer Garden." Tonight's performance will last about two hours, with a fifteen-minute intermission. Refreshments will be available in the lobby during the break. Please remember that photography and video recording are not allowed during the show.
? Where is the announcement being made? | listening.location |
* At a theater
- At a museum
- At a garden
- At a cinema
= Nhà hát.
? How long is the intermission? | listening.detail |
* Fifteen minutes
- Ten minutes
- Twenty minutes
- Thirty minutes
= 15 phút.
? What are listeners NOT allowed to do? | listening.detail |
* Take photos
- Buy refreshments
- Leave the theater
- Use the restroom
= Không chụp ảnh.

@f10_p4_04 p=4 d=3 t=hr u=TEST
> M AU: Good morning, everyone. I'm pleased to welcome you to the first day of our customer service training program. Over the next three days, you'll learn how to handle customer complaints and use our new support software. Each afternoon, you'll practice with role-playing exercises. At the end of the program, you'll take a short test.
? Who most likely are the listeners? | listening.audience |
* Trainees
- Customers
- Software developers
- Managers
= Học viên đào tạo.
? What will the listeners do each afternoon? | listening.detail |
* Practice role-playing
- Take a test
- Meet customers
- Write reports
= Đóng vai thực hành.
? What will happen at the end of the program? | listening.next_action |
* A test will be given.
- A party will be held.
- Certificates will be mailed.
- New software will be installed.
= Bài kiểm tra ngắn.

@f10_p4_05 p=4 d=4 t=media u=TEST
> W UK: Good morning, and welcome to Travel Tips on Radio 9. Today we're talking about how to save money on summer vacations. My guest is Mark Chen, a travel blogger who has visited over fifty countries. Mark says the best way to save is to book flights at least two months in advance and to travel on weekdays. We'll take your calls after the break.
? Who is Mark Chen? | listening.detail | word_repeat
* Someone who writes about travel online
- The host of Travel Tips
- A travel agent
- An airline pilot
= Blogger du lịch đã tới hơn 50 nước.
? According to Mr. Chen, how can people save money? | listening.suggestion | word_repeat
* By avoiding weekend travel
- By traveling during the summer
- By booking flights two weeks ahead
- By visiting fewer countries
= Đặt vé trước ít nhất hai tháng và đi ngày thường. C sai thời gian.
? What will happen after the break? | listening.next_action |
* The audience will be able to phone in.
- Mr. Chen will describe a recent trip.
- A travel news report will be read.
- Another guest will be introduced.
= "We'll take your calls after the break."

@f10_p4_06 p=4 d=3 t=finance u=TEST
> M CA: Hello, Mr. Fisher. This is Jennifer from Valley Accounting. I wanted to remind you that the deadline for submitting your quarterly tax payment is next Friday. I've prepared the forms, and they're ready for your signature. Could you stop by our office this week to sign them? We're open until six every day.
? What is the purpose of the call? | listening.purpose |
* To give a deadline reminder
- To request a payment
- To offer a new service
- To report an error
= Nhắc hạn nộp thuế.
? What has the speaker prepared? | listening.detail |
* Some forms
- A contract
- An invoice
- A budget
= Biểu mẫu.
? What does the speaker ask Mr. Fisher to do? | listening.request |
* Visit the office
- Send an e-mail
- Make a payment online
- Call back tomorrow
= Ghé ký tên.

@f10_p4_07 p=4 d=4 t=retail u=TEST
g: Store Locations
g| Store | Address
g| Downtown | 12 Main Street
g| Northside | 85 Park Avenue
g| Westfield | 230 Lake Road
g| Eastgate | 47 River Drive
> W AU: Thank you for calling Fresh Market. Please note that our Park Avenue location is temporarily closed for renovation and will reopen next month. In the meantime, customers can visit our Downtown store, which is the closest location. All stores are open from seven A.M. to ten P.M. For online orders, please visit our website.
? Look at the graphic. Which store is temporarily closed? | listening.graphic | d=4
* Northside
- Downtown
- Westfield
- Eastgate
= Park Avenue → Northside.
? Why is the store closed? | listening.reason |
* It is being renovated.
- It is moving.
- A holiday is being observed.
- It has a staff shortage.
= Đang sửa chữa.
? What are the store hours? | listening.detail |
* 7 A.M. to 10 P.M.
- 8 A.M. to 9 P.M.
- 9 A.M. to 6 P.M.
- 24 hours
= 7 giờ sáng đến 10 giờ tối.

@f10_p4_08 p=4 d=4 t=construction u=TEST
> M US: Good morning, team. Before we begin, I want to update you on the progress of the hospital construction project. We're about two weeks ahead of schedule, thanks to the good weather. However, the delivery of steel beams has been delayed until Thursday. Until then, we'll focus on interior work on the first floor. Please check with your supervisor for your assignments.
? Who most likely are the listeners? | listening.listener |
* Construction workers
- Hospital staff
- Steel suppliers
- Weather forecasters
= Đội thi công bệnh viện.
? What problem does the speaker mention? | listening.problem | word_repeat
* Some materials will arrive later than expected.
- The project is two weeks behind schedule.
- Bad weather has stopped work.
- The first floor needs to be rebuilt.
= Dầm thép giao trễ đến thứ Năm. B ngược: dự án đang vượt tiến độ.
? What are the listeners asked to do? | listening.request |
* Get their tasks from their supervisors
- Work on the roof until Thursday
- Unload the steel beams
- Take Thursday off
= "Please check with your supervisor for your assignments."

@f10_p4_09 p=4 d=4 t=technology u=TEST
> W CA: Thank you for attending this webinar on cybersecurity for small businesses. One of the most common risks is weak passwords. I recommend using passwords that are at least twelve characters long and changing them every three months. In a few minutes, I'll show you a free tool that can help you manage your passwords safely.
? What is the topic of the webinar? | listening.main_idea |
* Online security
- Website design
- Social media marketing
- Accounting software
= An ninh mạng.
? What does the speaker recommend? | listening.suggestion |
* Using long passwords
- Hiring an IT firm
- Buying new computers
- Avoiding e-mail
= Mật khẩu ít nhất 12 ký tự.
? What will the speaker do next? | listening.next_action |
* Demonstrate a tool
- Answer questions
- Show a video
- Introduce a guest
= Giới thiệu công cụ miễn phí.

@f10_p4_10 p=4 d=4 t=events u=TEST
g: Festival Activities
g| Time | Activity
g| 10:00 | Pottery Workshop
g| 12:00 | Food Tasting
g| 2:00 | Painting Class
g| 4:00 | Live Music
> M AU: Welcome to the Maple Valley Arts Festival. Before we start, I have an announcement. The instructor for the painting class is running late, so that class will now be held at the end of the day. The live music will move to its time slot. All other activities will take place as scheduled. Maps of the festival grounds are available at the information booth.
? What problem does the speaker mention? | listening.problem |
* An instructor is late.
- An activity was canceled.
- The weather is bad.
- A booth is closed.
= Giáo viên vẽ đến muộn.
? Look at the graphic. When will the live music begin? | listening.graphic | d=4
* At 2:00
- At 10:00
- At 12:00
- At 4:00
= Nhạc sống chuyển sang khung 2:00.
? What is available at the information booth? | listening.detail |
* Maps
- Tickets
- Snacks
- Art supplies
= Bản đồ.
