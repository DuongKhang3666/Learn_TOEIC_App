// Full test 15 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f15_p1_01 p=1 d=1 t=travel u=TEST img=f15_p1_01.jpg
img: A person is walking in shallow water where waves reach a wide sandy beach. The sky is clear and blue.
? _ | listening.photo_action |
* A person is walking along the shore.
- A person is lying on the sand.
- Some people are sailing a boat.
- A person is building a sandcastle.
= Một người đi bộ ở mép nước.
~ shore, wave

@f15_p1_02 p=1 d=2 t=housing u=TEST img=f15_p1_02.jpg
img: A small brick house with a white door and a gray roof stands on a street corner. A blue car is parked in front of it. A wooden gate is open at the side.
? _ | listening.photo_state | person_absent
* A car is parked in front of a building.
- A roof is being repaired.
- A man is opening a gate.
- A house is being painted white.
= Xe đậu trước nhà. Không có người.
~ brick, gate

@f15_p1_03 p=1 d=3 t=events u=TEST img=f15_p1_03.jpg
img: An elegant hall with a decorated ceiling has rows of chairs facing a low stage. A table and a small cart stand on the stage. No one is in the room.
? _ | listening.photo_state | person_absent
* Chairs have been arranged in front of a stage.
- An audience is applauding a speaker.
- Some chairs are being stacked.
- A ceiling is being painted.
= Ghế xếp hướng về sân khấu; không có khán giả.
~ stage, ceiling

@f15_p1_04 p=1 d=3 t=travel u=TEST img=f15_p1_04.jpg
img: Travelers are waiting beside a baggage carousel at an airport. One woman is bending down to lift a black suitcase, and others are standing with their luggage. Screens hang above the carousel.
? _ | listening.photo_action |
* A woman is reaching for a suitcase.
- Some passengers are boarding a plane.
- Suitcases are being loaded onto a cart.
- A screen is being installed.
= Người phụ nữ cúi lấy vali ở băng chuyền hành lý.
~ baggage carousel, luggage

@f15_p1_05 p=1 d=4 t=dining u=TEST img=f15_p1_05.jpg
img: A large round table in a private dining room is set with plates, glasses, chopsticks, and pink folded napkins. A teapot sits on a glass turntable in the center. No one is seated.
? _ | listening.photo_state | person_absent
* A table has been set for a meal.
- Some diners are being served tea.
- A server is folding napkins.
- Some dishes are being cleared away.
= Bàn đã bày sẵn cho bữa ăn; không có người.
~ napkin, turntable

@f15_p1_06 p=1 d=5 t=transportation u=TEST img=f15_p1_06.jpg
img: An old-fashioned train is stopped at a station platform. A man in a uniform and cap is standing by an open door, and several passengers, one pushing a stroller, are walking on the platform.
? _ | listening.photo_action | wrong_action
* Some people are walking along a platform.
- A train is pulling out of a station.
- A conductor is collecting tickets inside a train.
- Passengers are sitting on a bench.
= Hành khách đi dọc sân ga; tàu đang đứng yên.
~ platform, conductor

// Part 2 — 25 question-response items
@f15_p2_01 p=2 d=1 t=office u=TEST
> W AU: Who ordered the new filing cabinets?
? _ | listening.wh_question | wrong_wh
* Our office manager did.
- They're made of metal.
- Last Tuesday.
= Hỏi Who.

@f15_p2_02 p=2 d=1 t=travel u=TEST
> M US: What time does check-in start at the hotel?
? _ | listening.wh_question | wrong_wh
* At three in the afternoon.
- At the front desk.
- For two nights.
= Hỏi What time.

@f15_p2_03 p=2 d=1 t=retail u=TEST
> W UK: Where can I try on these pants?
? _ | listening.wh_question | wrong_wh
* The fitting rooms are at the back.
- They're forty dollars.
- A medium, I think.
= Hỏi Where.

@f15_p2_04 p=2 d=1 t=dining u=TEST
> M CA: Do you serve breakfast all day?
? _ | listening.yes_no |
* Only until eleven, I'm afraid.
- Eggs and toast, please.
- We had breakfast early.
= Chỉ đến 11 giờ.

@f15_p2_05 p=2 d=2 t=hr u=TEST
> W US: How long is the probation period for new staff?
? _ | listening.wh_question | wrong_wh
* Three months.
- About twenty new staff.
- In the HR handbook.
= Hỏi How long.

@f15_p2_06 p=2 d=2 t=technology u=TEST
> M AU: Why is my e-mail account locked?
? _ | listening.wh_question |
* You entered the wrong password too many times.
- I'll lock the door.
- It's a new account.
= Lý do: nhập sai mật khẩu.

@f15_p2_07 p=2 d=2 t=events u=TEST
> W CA: Should we serve coffee or tea at the reception?
? _ | listening.choice |
* Let's offer both.
- Yes, it's a reception.
- In the lobby.
= Phục vụ cả hai.

@f15_p2_08 p=2 d=2 t=office u=TEST
> M UK: Could you send me the meeting minutes?
? _ | listening.request |
* I'll e-mail them this afternoon.
- It lasted thirty minutes.
- I'll meet you there.
= Đồng ý gửi. B bẫy minutes.

@f15_p2_09 p=2 d=2 t=shipping u=TEST
> W AU: Have the packing boxes been delivered?
? _ | listening.yes_no |
* They're stacked in the hallway.
- Pack them carefully.
- Three boxes of pens.
= Đã giao, xếp ở hành lang.

@f15_p2_10 p=2 d=2 t=finance u=TEST
> M US: When will the new budget be approved?
? _ | listening.wh_question | wrong_wh
* At next week's board meeting.
- About two million dollars.
- By the finance team.
= Hỏi When.

@f15_p2_11 p=2 d=3 t=management u=TEST
> W UK: The Singapore office reached its sales target early.
? _ | listening.statement |
* That's impressive news.
- I've been to Singapore.
- The target is on the wall.
= Trần thuật → phản hồi.

@f15_p2_12 p=2 d=3 t=retail u=TEST
> W CA: Why don't you ask the manager about a discount?
? _ | listening.suggestion |
* I already did, but he said no.
- Because it's on sale.
- The manager's office.
= Đề xuất → đã hỏi rồi.

@f15_p2_13 p=2 d=3 t=dining u=TEST
> M AU: Didn't you order the vegetarian pasta?
? _ | listening.negative_question |
* No, I changed my order to the salad.
- It's a popular dish.
- The pasta is homemade.
= Đã đổi món.

@f15_p2_14 p=2 d=3 t=hr u=TEST
> M US: How did the interviews go yesterday?
? _ | listening.wh_question |
* We found two strong candidates.
- In the conference room.
- They start at nine.
= Hỏi kết quả.

@f15_p2_15 p=2 d=3 t=transportation u=TEST
> W AU: The highway is closed because of the snow.
? _ | listening.statement |
* Then we'd better take the train.
- It snowed last winter.
- The high way is faster.
= Trần thuật → giải pháp.

@f15_p2_16 p=2 d=3 t=office u=TEST
> M UK: Do you know who's using the storage closet?
? _ | listening.indirect_question |
* The marketing team keeps its posters there.
- It closes at five.
- I'll store them for you.
= Câu hỏi gián tiếp → đội marketing.

@f15_p2_17 p=2 d=3 t=travel u=TEST
> W US: Which terminal does our flight leave from?
? _ | listening.wh_question |
* It's printed on your boarding pass.
- At ten fifteen.
- A window seat.
= Trả lời gián tiếp.

@f15_p2_18 p=2 d=4 t=marketing u=TEST
> M CA: You're presenting the new logo tomorrow, aren't you?
? _ | listening.tag_question |
* Actually, it's been moved to Friday.
- I like the new logo.
- A large presentation.
= Câu hỏi đuôi → dời sang thứ Sáu.

@f15_p2_19 p=2 d=4 t=office u=TEST
> W UK: Could I use your calculator to check these figures?
? _ | listening.request |
* Help yourself; it's next to the monitor.
- The figures were higher this year.
- I checked out of the hotel.
= Đồng ý: cứ lấy dùng.

@f15_p2_20 p=2 d=4 t=manufacturing u=TEST
> M AU: Who's responsible for checking the safety equipment?
? _ | listening.wh_question |
* Each shift supervisor.
- It's very safe.
- Every Monday.
= Hỏi Who.

@f15_p2_21 p=2 d=4 t=finance u=TEST
> W CA: Is the conference fee refundable?
? _ | listening.yes_no |
* Only if you cancel a month in advance.
- It's two hundred dollars.
- The conference was great.
= Chỉ hoàn tiền nếu hủy trước một tháng.

@f15_p2_22 p=2 d=4 t=events u=TEST
> M US: Let's send the guests a reminder about the dinner.
? _ | listening.suggestion |
* I'll write one this afternoon.
- The dinner was excellent.
- About fifty guests.
= Đề xuất → đồng ý làm.

@f15_p2_23 p=2 d=4 t=technology u=TEST
> W UK: Would you like the files on a USB drive or in an e-mail?
? _ | listening.choice |
* An e-mail is fine.
- Yes, I would.
- They're large files.
= Chọn e-mail.

@f15_p2_24 p=2 d=5 t=housing u=TEST
> M CA: How much is the rent for the apartment downtown?
? _ | listening.wh_question |
* It was taken this morning.
- It's on the fourth floor.
- Two bedrooms.
= Trả lời gián tiếp: đã có người thuê.

@f15_p2_25 p=2 d=5 t=management u=TEST
> W AU: Weren't the new policies supposed to start this month?
? _ | listening.negative_question |
* The legal team asked for more time.
- I'll start next week.
- They're on page two.
= Pháp chế xin thêm thời gian.

// Part 3 — 13 conversations (2 three-speaker, graphics at 11-13)
@f15_p3_01 p=3 d=2 t=dining u=TEST
> W UK: Excuse me, I ordered the chicken sandwich about thirty minutes ago, but it hasn't arrived.
> M AU: I'm so sorry. I just checked with the kitchen, and it's coming right now. They're very busy with a large group today.
> W UK: OK, thanks. I have to be back at work in twenty minutes.
> M AU: I'll bring your bill with your food so you won't have to wait.
? What is the woman's problem? | listening.problem |
* Her food is late.
- Her order is wrong.
- Her bill is incorrect.
- Her table is dirty.
= Bánh mì chưa ra.
? Why is the kitchen busy? | listening.reason |
* It is serving a large group.
- A cook is absent.
- An oven is broken.
- It is lunchtime.
= Phục vụ một nhóm lớn.
? What does the man offer to do? | listening.offer |
* Bring the bill early
- Give a free dessert
- Pack the food to go
- Change her order
= Mang hóa đơn cùng đồ ăn.
~ order, bill

@f15_p3_02 p=3 d=2 t=office u=TEST
> M CA: Hi, Janet. I'm going to the supply store this afternoon. Do you need anything?
> W US: Actually, yes. Could you get me some colored folders? I'm organizing the client files.
> M CA: Sure. How many do you need?
> W US: Two packs should be enough. And please keep the receipt so I can add it to my expense report.
? Where is the man going this afternoon? | listening.location |
* To a supply store
- To a client's office
- To the bank
- To the post office
= Cửa hàng văn phòng phẩm.
? What is the woman doing? | listening.detail |
* Organizing some files
- Writing a report
- Meeting a client
- Cleaning her desk
= Sắp xếp hồ sơ khách hàng.
? What does the woman ask the man to do? | listening.request |
* Keep a receipt
- Buy some pens
- Call a client
- Pay with cash
= Giữ hóa đơn.
~ folder, expense report

@f15_p3_03 p=3 d=3 t=technology u=TEST
> M US: Linda, Kofi, thanks for coming. Our new website goes live next Monday.
> W CA: Is the online store working yet?
> M US: Almost. We still need to test the payment system.
> M AU: I can do that tomorrow. I'll make some test orders with different credit cards.
> W CA: Great. I'll write the e-mail to customers announcing the launch.
? What are the speakers preparing for? | listening.main_idea |
* The launch of a website
- A sales meeting
- A store opening
- A customer survey
= Website mới chạy thứ Hai.
? What still needs to be tested? | listening.detail |
* A payment system
- A mobile app
- A delivery service
- A search function
= Hệ thống thanh toán.
? What will Linda do? | listening.next_action |
* Write to customers
- Make test orders
- Design a web page
- Call a bank
= Viết e-mail thông báo ra mắt.
~ go live, launch

@f15_p3_04 p=3 d=3 t=travel u=TEST
> W AU: Hi, I'm calling to confirm my car rental for Saturday. The reservation is under Lopez.
> M UK: Yes, Ms. Lopez. A compact car, picking up at the airport at ten A.M.
> W AU: Actually, my flight was changed. I won't land until two.
> M UK: No problem. I'll change the pickup time. Our airport desk is open until midnight.
? Why is the woman calling? | listening.purpose |
* To confirm a reservation
- To buy a plane ticket
- To book a hotel
- To complain about a car
= Xác nhận thuê xe.
? What has changed? | listening.problem |
* The woman's flight time
- The type of car
- The pickup location
- The rental price
= Chuyến bay đổi giờ.
? What does the man say about the airport desk? | listening.detail |
* It is open late.
- It has moved.
- It is closed on Saturdays.
- It has a long line.
= Mở đến nửa đêm.
~ compact car, pickup

@f15_p3_05 p=3 d=3 t=hr u=TEST
> M AU: Rita, I've been asked to give a talk at the industry conference in May. Would you be able to help me prepare?
> W UK: Of course. What's the topic?
> M AU: How we reduced employee turnover last year.
> W UK: That's a great topic. I have all the survey data from our exit interviews.
> M AU: Perfect. Let's meet on Thursday to go through it.
? What has the man been asked to do? | listening.main_idea |
* Give a speech
- Organize a conference
- Conduct interviews
- Write a report
= Phát biểu tại hội nghị.
? What does the woman say she has? | listening.detail |
* Some survey results
- A conference schedule
- A list of speakers
- Some presentation slides
= Dữ liệu khảo sát phỏng vấn nghỉ việc.
? When will the speakers meet? | listening.detail |
* On Thursday
- In May
- Tomorrow
- Next month
= Thứ Năm.
~ turnover, exit interview

@f15_p3_06 p=3 d=3 t=retail u=TEST
> W CA: Hi, Marcus. The new spring clothing has arrived, but there's no space on the shelves.
> M US: We still have a lot of winter coats. Let's put them on sale.
> W CA: Good idea. How much of a discount?
> M US: Let's start at forty percent. Can you make the signs?
> W CA: Sure, but the printer in the back is out of ink.
? What problem does the woman mention? | listening.problem |
* There is not enough display space.
- Some clothes are damaged.
- A shipment is late.
- A customer is unhappy.
= Không còn chỗ trên kệ.
? What does the man suggest? | listening.suggestion |
* Reducing the price of some items
- Returning the spring clothing
- Opening another store
- Ordering more shelves
= Giảm giá áo khoác mùa đông.
? What does the woman imply when she says, "the printer in the back is out of ink"? | listening.implied_meaning | d=5
* She cannot make the signs right away.
- She needs a new printer.
- She already printed the signs.
- She wants the man to buy ink.
= Chưa in biển ngay được.
~ discount, display

@f15_p3_07 p=3 d=3 t=events u=TEST
> M UK: Hello, I'm calling about the concert at City Hall on Friday. Are there any tickets left?
> W AU: Only a few seats in the balcony. They're thirty-five dollars each.
> M UK: I'll take two. Is there parking nearby?
> W AU: Yes, the garage on Lake Street is free after six for concert guests. Just show your ticket.
? What does the man want to do? | listening.purpose |
* Buy concert tickets
- Reserve a parking space
- Book a hotel
- Cancel a reservation
= Mua vé hòa nhạc.
? Where are the remaining seats? | listening.detail |
* In the balcony
- Near the stage
- In the back row
- On the floor level
= Ban công.
? What does the woman say about parking? | listening.detail |
* It is free with a ticket.
- It is limited.
- It must be booked online.
- It is far away.
= Miễn phí sau 6 giờ khi xuất trình vé.
~ balcony, garage

@f15_p3_08 p=3 d=3 t=finance u=TEST
> W US: Hi, I'd like to transfer money to my daughter's account at another bank.
> M CA: Sure. Do you have her account number?
> W US: Yes, here it is. How long will it take?
> M CA: Transfers to other banks usually take one business day. If you need it sooner, we have a same-day service for ten dollars.
> W US: She needs it for her rent tomorrow, so one day is fine.
? Where most likely are the speakers? | listening.location |
* At a bank
- At a post office
- At a real estate agency
- At a school
= Chuyển tiền.
? What does the man offer? | listening.offer |
* A faster service for a fee
- A free account
- A lower interest rate
- A new credit card
= Dịch vụ trong ngày 10 đô.
? Why does the woman decline the offer? | listening.reason |
* The standard service is fast enough.
- She does not have enough money.
- She prefers to pay in cash.
- Her daughter can wait a week.
= Một ngày là đủ.
~ transfer, business day

@f15_p3_09 p=3 d=4 t=manufacturing u=TEST
> M AU: Hi, Sophie. Did you see the report from the quality inspection?
> W UK: Yes. About two percent of the bottles had loose caps.
> M AU: That's higher than usual. Should we stop the line?
> W UK: Well, the capping machine was serviced only last week.
> M AU: Then maybe it wasn't set up correctly. I'll ask the technician to come back today.
? What problem are the speakers discussing? | listening.problem |
* Some products are faulty.
- A delivery is late.
- A machine was stolen.
- A worker is absent.
= Nắp chai lỏng.
? Why does the woman say, "the capping machine was serviced only last week"? | listening.implied_meaning | d=5
* She is surprised that the machine has a problem.
- She thinks the machine should be replaced.
- She wants to change suppliers.
- She will service the machine herself.
= Vừa bảo trì mà vẫn lỗi → ngạc nhiên.
? What will the man do? | listening.next_action |
* Contact a technician
- Stop the production line
- Inspect the bottles
- Write a report
= Gọi kỹ thuật viên quay lại.
~ loose, capping machine

@f15_p3_10 p=3 d=4 t=office u=TEST
> W CA: Thanks for meeting, Ethan and Mia. We need to plan the office holiday party.
> M US: Last year we had it in the cafeteria. People said it felt too much like a normal workday.
> W AU: What about the Italian restaurant across the street? They have a private room.
> W CA: That sounds nice. Mia, could you find out how many people the room holds?
> W AU: Sure. I'll call them after lunch.
> M US: And I'll send out a survey to see which dates work best.
? What are the speakers planning? | listening.main_idea |
* A holiday party
- A client dinner
- A training day
- A team trip
= Tiệc cuối năm.
? What was the problem with last year's party? | listening.problem |
* The location felt ordinary.
- The food was cold.
- Too few people came.
- It was too expensive.
= Ở căng tin, giống ngày làm việc bình thường.
? What will Ethan do? | listening.next_action |
* Send out a survey
- Call a restaurant
- Book a private room
- Decorate the cafeteria
= Gửi khảo sát chọn ngày.
~ private room, survey

@f15_p3_11 p=3 d=4 t=office u=TEST
g: Shared Office Spaces — Harbor Tower
g| Space | Desks | Monthly fee
g| Studio 1 | 2 | $600
g| Studio 2 | 4 | $1,100
g| Suite A | 6 | $1,500
g| Suite B | 10 | $2,300
> M UK: Hi, I run a small design company, and we're looking for office space. There are five of us now.
> W US: Then you'll need at least five desks. The smallest space that works for you is on the eighth floor.
> M UK: Great. Does the price include Internet?
> W US: Yes, and you can use the meeting rooms on the ground floor for free. Would you like to see it today?
? What kind of business does the man run? | listening.detail |
* A design company
- A law firm
- A travel agency
- A restaurant
= Công ty thiết kế nhỏ.
? Look at the graphic. How much will the man most likely pay each month? | listening.graphic | d=4
* $1,500
- $600
- $1,100
- $2,300
= Cần ít nhất năm bàn → nhỏ nhất phù hợp là Suite A (6 bàn) → 1.500 đô.
? What does the woman say is free? | listening.detail |
* The use of meeting rooms
- Parking
- Office furniture
- Cleaning services
= Phòng họp tầng trệt miễn phí.
~ office space, suite

@f15_p3_12 p=3 d=4 t=travel u=TEST
g: Tour Packages
g| Package | Days | Includes
g| Coastal | 3 | Hotel, breakfast
g| Mountain | 4 | Hotel, all meals
g| City Lights | 2 | Hotel, museum pass
g| Island | 5 | Hotel, ferry, breakfast
> W AU: I'm interested in a short trip next month, but I can only take four days off.
> M CA: We have several packages that would work. Do you want meals included?
> W AU: Yes, I'd like all my meals included so I don't have to worry about restaurants.
> M CA: Then this package is the one for you. It's very popular in the fall.
? What is the woman planning? | listening.main_idea |
* A vacation
- A business trip
- A move
- A conference
= Chuyến du lịch ngắn.
? Look at the graphic. Which package will the woman most likely choose? | listening.graphic | d=4
* Mountain
- Coastal
- City Lights
- Island
= Bốn ngày, bao gồm tất cả bữa ăn → Mountain.
? What does the man say about the package? | listening.detail |
* It is popular in the fall.
- It is on sale.
- It is new this year.
- It is almost full.
= Phổ biến vào mùa thu.
~ package, meals included

@f15_p3_13 p=3 d=5 t=marketing u=TEST
g: Survey — Favorite Flavor
g| Flavor | Votes
g| Vanilla | 420
g| Chocolate | 380
g| Strawberry | 210
g| Mint | 150
> M US: Here are the results of our ice cream flavor survey. Vanilla came first, as always.
> W UK: Right. But I'm surprised the flavor in third place did so well. We only introduced it in June.
> M US: That's true. Maybe we should feature it in the summer advertising campaign.
> W UK: Good idea. I'll talk to the design team about new posters.
? What did the speakers' company do in June? | listening.detail |
* Introduce a new flavor
- Open a new store
- Conduct a survey
- Change its logo
= Ra mắt hương vị mới.
? Look at the graphic. How many votes did the new flavor receive? | listening.graphic | d=4
* 210
- 420
- 380
- 150
= Vị đứng thứ ba → dâu tây 210.
? What will the woman do next? | listening.next_action |
* Speak with designers
- Order more ice cream
- Lower the price
- Conduct another survey
= Bàn với nhóm thiết kế về áp phích.
~ flavor, feature

// Part 4 — 10 talks (implied meaning in talks 1-8, graphics at 9-10)
@f15_p4_01 p=4 d=2 t=transportation u=TEST
> M CA: Attention, passengers. The 4:15 express train to Newport is now arriving on Platform 6. This train will stop only at Hillside and Newport. Passengers traveling to Oak Grove or Bayview should take the local train, which departs from Platform 2 at 4:25. Please stand behind the yellow line as the train approaches.
? Where is the announcement being made? | listening.location |
* At a train station
- At an airport
- At a bus stop
- At a ferry terminal
= Tàu tốc hành.
? What is mentioned about the express train? | listening.detail |
* It makes only two stops.
- It is delayed.
- It is very crowded.
- It goes to Bayview.
= Chỉ dừng Hillside và Newport.
? What are passengers going to Oak Grove told to do? | listening.request |
* Take a different train
- Buy new tickets
- Wait at Platform 6
- Change trains at Hillside
= Đi tàu thường ở sân ga 2.
~ express, platform

@f15_p4_02 p=4 d=3 t=office u=TEST
> W UK: Hi, Marco. It's Gwen from accounting. I'm looking at your expense report from the Toronto trip. Everything looks fine, but I can't find the receipt for your hotel. I know you were very busy that week. If you can't find it, you can ask the hotel to e-mail you a copy. I'll need it by Friday to process your payment.
? Why is the speaker calling? | listening.purpose |
* A document is missing.
- A payment was late.
- A trip was canceled.
- A hotel was overbooked.
= Thiếu hóa đơn khách sạn.
? Why does the speaker say, "I know you were very busy that week"? | listening.implied_meaning | d=5
* To show she understands why something was forgotten
- To ask him to work overtime
- To complain about his schedule
- To explain a delay in payment
= Thông cảm vì anh quên.
? What does the speaker need by Friday? | listening.request |
* A receipt
- A signature
- A new report
- A travel plan
= Cần hóa đơn trước thứ Sáu.
~ expense report, process

@f15_p4_03 p=4 d=3 t=media u=TEST
> M US: Good evening, and welcome to Book Corner on Radio 92. Tonight, I'm talking with novelist Karen Hughes, whose latest book, The River House, has been on the best-seller list for ten weeks. Karen used to be a journalist before she started writing fiction. We'll talk about how her reporting experience helps her write. And at the end of the show, she'll read a short passage from her new book.
? Who is Karen Hughes? | listening.detail |
* An author
- A radio host
- A bookstore owner
- A teacher
= Tiểu thuyết gia.
? What did Karen Hughes do before writing fiction? | listening.detail |
* She worked as a reporter.
- She owned a bookstore.
- She was a teacher.
- She was a radio host.
= Từng là nhà báo.
? What will happen at the end of the show? | listening.next_action |
* A reading from a book
- A listener contest
- A weather report
- A music program
= Đọc một đoạn sách.
~ best-seller, passage

@f15_p4_04 p=4 d=3 t=retail u=TEST
> W AU: Hi, this message is for Mr. Kumar. This is Jenny from Bloom Florists. I'm calling about the flowers you ordered for your mother's birthday. Unfortunately, we've run out of yellow roses. We could use white roses instead, or add sunflowers to keep the yellow color. Please call me back by noon today, so we can still deliver them on time this afternoon.
? Why is the speaker calling? | listening.purpose |
* To report a problem with an order
- To confirm a payment
- To announce a sale
- To ask for a review
= Hết hoa hồng vàng.
? What does the speaker suggest? | listening.suggestion |
* Choosing different flowers
- Changing the delivery date
- Picking up the order
- Canceling the order
= Thay hoa khác.
? What should the listener do by noon? | listening.request |
* Return a call
- Visit the shop
- Pay for the order
- Send an address
= Gọi lại trước trưa.
~ florist, run out

@f15_p4_05 p=4 d=3 t=hr u=TEST
> M UK: Good morning, everyone. Before we start today's meeting, I'd like to welcome our new team member, Hana Sato. Hana joins us from our Osaka office, where she worked in product design for six years. She'll be leading the redesign of our kitchen appliance line. Hana's desk is next to mine. She'll be asking many of you for input.
? What is the purpose of the announcement? | listening.purpose |
* To introduce a new colleague
- To announce a promotion
- To explain a new product
- To schedule a trip to Osaka
= Giới thiệu thành viên mới.
? What will Hana Sato lead? | listening.detail |
* A product redesign
- A sales campaign
- A training program
- An office move
= Thiết kế lại dòng đồ gia dụng nhà bếp.
? Why does the speaker say, "She'll be asking many of you for input"? | listening.implied_meaning | d=5
* To encourage listeners to help her
- To warn listeners about extra work
- To explain why she is late
- To ask listeners to stay quiet
= Khuyến khích mọi người hỗ trợ góp ý.
~ input, appliance

@f15_p4_06 p=4 d=3 t=travel u=TEST
> W US: Welcome to the Old Town walking tour. My name is Lucy, and I'll be your guide today. We'll visit the town's oldest church, the market square, and the clock tower. The tour takes about ninety minutes and ends at the harbor. Please keep up with the group, as the streets get crowded. If you have any questions, feel free to ask at any time.
? Who is the speaker? | listening.speaker |
* A tour guide
- A shop owner
- A bus driver
- A church member
= Hướng dẫn viên.
? Where will the tour end? | listening.detail |
* At the harbor
- At the church
- At the market square
- At the clock tower
= Kết thúc ở bến cảng.
? What are listeners asked to do? | listening.request |
* Stay with the group
- Buy tickets
- Take photos
- Wear comfortable shoes
= Theo kịp nhóm.
~ market square, harbor

@f15_p4_07 p=4 d=4 t=finance u=TEST
> M AU: Thank you all for attending this quarter's financial review. I'm pleased to report that our revenue increased by eight percent compared with the same period last year. Most of this growth came from our online store. However, our shipping costs also went up. Next quarter, we'll be negotiating new rates with our delivery partners. I'll now hand over to Sarah, who will go through the numbers in more detail.
? What is the speaker mainly discussing? | listening.main_idea |
* Financial results
- A new product
- Hiring plans
- A customer survey
= Kết quả tài chính quý.
? Where did most of the growth come from? | listening.detail |
* Online sales
- New stores
- Overseas markets
- Lower costs
= Cửa hàng trực tuyến.
? What will happen next quarter? | listening.next_action |
* New shipping rates will be discussed.
- A store will open.
- Prices will be raised.
- Staff will be hired.
= Đàm phán giá vận chuyển mới.
~ revenue, negotiate

@f15_p4_08 p=4 d=4 t=events u=TEST
> W CA: Good afternoon, and thank you for coming to the Greenville Home and Garden Show. This year we have over one hundred exhibitors, from furniture makers to landscape designers. Free gardening workshops run every hour in Hall C. Lunch is available at the food trucks outside. Now, many of you are asking about the prize drawing. Make sure you've dropped your ticket in the box at the entrance.
? What is the event? | listening.main_idea |
* A home and garden show
- A food festival
- A furniture sale
- A gardening contest
= Triển lãm nhà và vườn.
? Where are the workshops held? | listening.location |
* In Hall C
- Outside
- At the entrance
- In Hall A
= Hội trường C.
? Why does the speaker say, "Make sure you've dropped your ticket in the box at the entrance"? | listening.implied_meaning | d=5
* To explain how to enter the drawing
- To ask listeners to leave
- To announce a lost ticket
- To explain how to buy food
= Muốn tham gia rút thăm phải bỏ vé vào hộp.
~ exhibitor, drawing

@f15_p4_09 p=4 d=4 t=retail u=TEST
g: Store Hours
g| Day | Hours
g| Monday–Thursday | 9 A.M.–8 P.M.
g| Friday | 9 A.M.–10 P.M.
g| Saturday | 10 A.M.–10 P.M.
g| Sunday | 11 A.M.–6 P.M.
> M US: Good evening, shoppers. We'd like to remind you that we're having a special late-night sale tonight. Because of this, we'll be open until ten o'clock tonight, two hours later than usual. All shoes and accessories are thirty percent off until closing. Our café on the second floor will also stay open late. Thank you for shopping with us.
? What is being announced? | listening.main_idea |
* A late-night sale
- A new café
- A store closing
- A holiday schedule
= Đợt giảm giá đêm.
? Look at the graphic. What day is it today? | listening.graphic | d=4
* Monday
- Friday
- Saturday
- Sunday
= Mở đến 10 giờ, muộn hơn thường lệ 2 giờ → ngày thường đóng 8 giờ → thứ Hai.
? What will stay open late? | listening.detail |
* A café
- A parking garage
- A pharmacy
- A bank
= Quán cà phê tầng 2.
~ accessories, closing

@f15_p4_10 p=4 d=5 t=manufacturing u=TEST
g: Production by Factory — March
g| Factory | Units
g| Northfield | 12,000
g| Riverside | 9,500
g| Eastgate | 7,200
g| Westbrook | 4,800
> W UK: Let's look at the production numbers for March. As expected, Northfield produced the most. However, I'm concerned about the factory that came in last. It installed new equipment in February, so its numbers should have gone up. I'd like our engineering team to visit that site next week to see what's happening. Daniel, please arrange the trip.
? What is the speaker discussing? | listening.main_idea |
* Production results
- A new factory
- Staff training
- Equipment prices
= Sản lượng tháng Ba.
? Look at the graphic. Which factory does the speaker want to investigate? | listening.graphic | d=4
* Westbrook
- Northfield
- Riverside
- Eastgate
= Đứng cuối → Westbrook.
? What is Daniel asked to do? | listening.request |
* Organize a visit
- Buy new equipment
- Write a report
- Hire engineers
= Sắp xếp chuyến đi.
~ engineering, site
