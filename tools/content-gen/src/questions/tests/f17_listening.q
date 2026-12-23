// Full test 17 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f17_p1_01 p=1 d=1 t=dining u=TEST img=f17_p1_01.jpg
img: A large café has a long wooden counter, hanging lights, and menu boards on the wall. Two employees are working behind the counter near a coffee sign.
? _ | listening.photo_action |
* Some employees are working behind a counter.
- Customers are sitting at a counter.
- A menu board is being taken down.
- Some lights are being hung from the ceiling.
= Nhân viên làm việc sau quầy.
~ counter, menu board

@f17_p1_02 p=1 d=2 t=travel u=TEST img=f17_p1_02.jpg
img: A passenger airplane is parked near a terminal building at an airport. Tall light poles stand on the wide paved area, and the sky is cloudy.
? _ | listening.photo_state | person_absent
* An airplane is parked near a terminal.
- An airplane is taking off.
- Passengers are walking across the runway.
- Some luggage is being loaded.
= Máy bay đỗ gần nhà ga; không cất cánh.
~ terminal, runway

@f17_p1_03 p=1 d=2 t=dining u=TEST img=f17_p1_03.jpg
img: A counter in a drink shop has small signs and leaflets on it. A large green menu with pictures of drinks hangs on the wall above. No one is behind the counter.
? _ | listening.photo_state | person_absent
* A menu has been posted above a counter.
- A server is pouring a drink.
- Customers are lined up at a counter.
- Some leaflets are being handed out.
= Thực đơn treo trên quầy; không có người.
~ menu, leaflet

@f17_p1_04 p=1 d=3 t=general u=TEST img=f17_p1_04.jpg
img: A short wooden footbridge crosses a small stream in a shady forest. Green ferns grow beside the path.
? _ | listening.photo_state | person_absent
* A small bridge crosses a stream.
- Some hikers are crossing a bridge.
- A bridge is being built.
- Some plants are being watered.
= Cây cầu gỗ nhỏ bắc qua suối. Không có người.
~ footbridge, stream

@f17_p1_05 p=1 d=4 t=general u=TEST img=f17_p1_05.jpg
img: Snow covers the ground in a forest. A small wooden bridge with railings crosses a creek, and a green sign stands on a post beside the path.
? _ | listening.photo_state | person_absent
* A sign has been posted beside a path.
- Snow is being cleared from a bridge.
- Some people are skiing through the woods.
- A sign is being painted.
= Biển báo dựng cạnh lối đi.
~ creek, railing

@f17_p1_06 p=1 d=4 t=transportation u=TEST img=f17_p1_06.jpg
img: A green bicycle is parked in a metal bike rack on a tiled plaza. A low wall with plants is behind it, and tall buildings stand in the distance.
? _ | listening.photo_state | person_absent
* A bicycle has been left in a rack.
- A cyclist is adjusting a bicycle seat.
- Some bicycles are being delivered.
- A rack is being removed from a plaza.
= Xe đạp để trong giá. Không có người.
~ bike rack, plaza

// Part 2 — 25 question-response items
@f17_p2_01 p=2 d=1 t=office u=TEST
> W CA: Who's going to take notes at today's meeting?
? _ | listening.wh_question | wrong_wh
* Raymond offered to do it.
- In the small conference room.
- I noticed that too.
= Hỏi Who.

@f17_p2_02 p=2 d=1 t=dining u=TEST
> M US: Where's the closest place to get lunch around here?
? _ | listening.wh_question | wrong_wh
* There's a deli across the street.
- Around twelve thirty.
- I already had breakfast.
= Hỏi Where.

@f17_p2_03 p=2 d=1 t=travel u=TEST
> W UK: When are you leaving for the trade fair?
? _ | listening.wh_question | wrong_wh
* Early Wednesday morning.
- In Frankfurt.
- It was very fair.
= Hỏi When. "fair" bẫy âm.

@f17_p2_04 p=2 d=1 t=retail u=TEST
> M AU: How much are these running shoes?
? _ | listening.wh_question | wrong_wh
* They're on sale for sixty dollars.
- I run every morning.
- Size ten, please.
= Hỏi giá.

@f17_p2_05 p=2 d=2 t=hr u=TEST
> W US: Why was the interview moved to Thursday?
? _ | listening.wh_question | wrong_wh
* The candidate's flight was canceled.
- Yes, it went very well.
- To the third floor.
= Hỏi Why. "moved" không phải di chuyển chỗ.

@f17_p2_06 p=2 d=2 t=technology u=TEST
> M UK: What's the password for the guest Wi-Fi?
? _ | listening.wh_question |
* It's printed on the card at reception.
- The guests arrived early.
- It's very fast.
= Trả lời gián tiếp: in trên thẻ.

@f17_p2_07 p=2 d=2 t=shipping u=TEST
> W AU: How many packages are going out today?
? _ | listening.wh_question | wrong_wh
* About forty, I think.
- By express mail.
- Out the back door.
= Hỏi How many.

@f17_p2_08 p=2 d=2 t=events u=TEST
> M CA: Which caterer did we use for last year's banquet?
? _ | listening.wh_question | wrong_wh
* The one on Elm Street.
- About two hundred guests.
- It was a long year.
= Hỏi Which caterer.

@f17_p2_09 p=2 d=2 t=finance u=TEST
> W UK: Who approves expense reports in our department?
? _ | listening.wh_question | similar_sound
* Ms. Okafor does.
- The report was expensive.
- I approve of the idea.
= Hỏi Who. Bẫy lặp từ.

@f17_p2_10 p=2 d=3 t=housing u=TEST
> M US: How often is the garbage collected in this neighborhood?
? _ | listening.wh_question | wrong_wh
* Twice a week.
- At the end of the street.
- Just one bag.
= Hỏi How often.

@f17_p2_11 p=2 d=2 t=office u=TEST
> W CA: Is the copier on the second floor fixed yet?
? _ | listening.yes_no |
* The technician is working on it now.
- Two copies, please.
- On the second floor.
= Chưa, đang sửa.

@f17_p2_12 p=2 d=2 t=travel u=TEST
> M AU: Do you have a reservation with us tonight?
? _ | listening.yes_no |
* Yes, under the name Dubois.
- It's a nice night.
- I'd like the fish.
= Có, tên Dubois.

@f17_p2_13 p=2 d=3 t=marketing u=TEST
> W US: Has the new brochure been sent to the printer?
? _ | listening.yes_no | similar_sound
* Not until the client approves it.
- He's a new employee.
- The printer is out of paper.
= Chưa, chờ khách duyệt. Bẫy lặp "printer".

@f17_p2_14 p=2 d=3 t=transportation u=TEST
> M UK: Are you driving to the conference, or taking the train?
? _ | listening.choice |
* I'll get a ride with Sarah.
- Yes, the conference is in May.
- The train station is new.
= Lựa chọn thứ ba: đi nhờ xe.

@f17_p2_15 p=2 d=3 t=dining u=TEST
> W AU: Would you like soup or a salad with your meal?
? _ | listening.choice |
* A salad, please.
- Yes, I would.
- It's very delicious.
= Chọn một.

@f17_p2_16 p=2 d=3 t=office u=TEST
> M CA: Could you print a copy of the agenda for me?
? _ | listening.request |
* Sure, I'll bring it right over.
- The agent is on the phone.
- No, I didn't.
= Đồng ý.

@f17_p2_17 p=2 d=3 t=retail u=TEST
> W UK: Would you mind wrapping this as a gift?
? _ | listening.request |
* Not at all. Which paper would you like?
- It's a great gift.
- I'll mind the store.
= "Not at all" = đồng ý.

@f17_p2_18 p=2 d=3 t=hr u=TEST
> M US: Why don't we hold the training session online?
? _ | listening.suggestion |
* That would save on travel costs.
- Because it's on the schedule.
- I hold the record.
= Đồng ý, nêu lợi ích.

@f17_p2_19 p=2 d=3 t=events u=TEST
> W CA: How about inviting a guest speaker to the workshop?
? _ | listening.suggestion |
* Do we have enough money in the budget?
- The workshop is on Monday.
- He spoke very clearly.
= Hỏi lại về ngân sách.

@f17_p2_20 p=2 d=4 t=technology u=TEST
> M AU: My computer keeps shutting down without warning.
? _ | listening.statement |
* You should call the help desk.
- The shop shuts at six.
- Warning signs are posted.
= Gợi ý giải pháp.

@f17_p2_21 p=2 d=4 t=manufacturing u=TEST
> W US: We've run out of packing boxes in the warehouse.
? _ | listening.statement |
* I'll order more this afternoon.
- The warehouse is on Fifth Avenue.
- She ran the marathon.
= Phản ứng xử lý.

@f17_p2_22 p=2 d=4 t=office u=TEST
> M UK: Weren't the new desks supposed to arrive today?
? _ | listening.negative_question |
* The delivery was moved to Monday.
- I'd like a bigger desk.
- They arrived at the airport.
= Dời sang thứ Hai.

@f17_p2_23 p=2 d=4 t=finance u=TEST
> W AU: Haven't you finished the budget proposal?
? _ | listening.negative_question |
* I'm just checking the last few figures.
- The proposal was approved last year.
- I'm finished with lunch.
= Gần xong.

@f17_p2_24 p=2 d=5 t=travel u=TEST
> M CA: You've been to the Lisbon office before, haven't you?
? _ | listening.tag_question |
* Only once, about three years ago.
- It's a lovely office.
- I'm going there by plane.
= Một lần.

@f17_p2_25 p=2 d=5 t=retail u=TEST
> W UK: Can you tell me when the store's next sale starts?
? _ | listening.indirect_question |
* It's on our website.
- The store is on Main Street.
- I'll sell it tomorrow.
= Gián tiếp: xem trên web.

// Part 3 — 13 conversations
@f17_p3_01 p=3 d=2 t=office u=TEST
> M US: Hi, Joan. I'm going to the café downstairs. Can I get you anything?
> W CA: Oh, thanks. A green tea would be great. Let me give you some money.
> M US: Don't worry about it. You bought coffee last week.
> W CA: That's kind of you. By the way, have you seen the new menu there? They now serve sandwiches.
? Where is the man going? | listening.detail |
* To a café
- To a meeting
- To a bank
- To a bakery
= Quán cà phê dưới lầu.
? What does the woman ask for? | listening.request |
* Tea
- Coffee
- A sandwich
- Water
= Trà xanh.
? What does the woman say about the café? | listening.detail |
* It has started selling sandwiches.
- It is closing early.
- It has raised its prices.
- It has moved.
= Có bánh sandwich.
~ downstairs, menu

@f17_p3_02 p=3 d=2 t=housing u=TEST
> W UK: Hello, I'm calling about the apartment on Oak Street that's advertised online. Is it still available?
> M AU: Yes, it is. It's a one-bedroom on the fourth floor with a balcony.
> W UK: Does the rent include electricity?
> M AU: Water is included, but electricity is separate. Would you like to see it this weekend?
? What is the woman calling about? | listening.purpose |
* An apartment for rent
- A furniture sale
- An electricity bill
- A repair request
= Căn hộ cho thuê.
? What is included in the rent? | listening.detail |
* Water
- Electricity
- Internet
- Parking
= Nước đã bao gồm.
? What does the man suggest? | listening.suggestion |
* Visiting the apartment
- Signing a contract
- Calling back later
- Checking a website
= Xem nhà cuối tuần.
~ balcony, separate

@f17_p3_03 p=3 d=3 t=retail u=TEST
> W US: Paul, Nina, sales of our winter jackets are much lower than last year.
> M UK: The weather has been unusually warm.
> W CA: Maybe we could move the jackets to the back and put the spring collection at the front.
> W US: Good idea. Paul, can you help Nina with that this evening after we close?
? What problem is being discussed? | listening.problem |
* Poor sales of a product
- A late delivery
- A shortage of staff
- Damaged items
= Áo khoác bán chậm.
? According to the man, what is the cause of the problem? | listening.reason |
* Warm weather
- High prices
- Poor quality
- A competitor's sale
= Thời tiết ấm bất thường.
? What will the man do this evening? | listening.next_action |
* Rearrange some merchandise
- Order more jackets
- Lower some prices
- Work at another store
= Sắp xếp lại hàng.
~ collection, unusually

@f17_p3_04 p=3 d=3 t=health u=TEST
> M CA: Good morning, Brightside Dental. How can I help you?
> W AU: Hi, I have a cleaning appointment on Friday at ten, but something has come up at work.
> M CA: I see. We have an opening next Tuesday at three o'clock.
> W AU: That works. And could you send me a reminder by text message?
? Why is the woman calling? | listening.purpose |
* To change an appointment
- To pay a bill
- To ask about a treatment
- To make a complaint
= Đổi lịch hẹn.
? When is the new appointment? | listening.detail |
* Next Tuesday
- This Friday
- Next Friday
- Tomorrow
= Thứ Ba tuần sau.
? What does the woman request? | listening.request |
* A text reminder
- A discount
- An earlier time
- A new dentist
= Tin nhắn nhắc lịch.
~ cleaning, opening

@f17_p3_05 p=3 d=3 t=marketing u=TEST
> W UK: Steve, the photos for our new catalog look great. When can we send it to the printer?
> M US: The product descriptions still need to be checked. Ana is reading them now.
> W UK: OK. We need the printed copies before the trade show on the twentieth.
> M US: Don't worry. I'll send it tomorrow at the latest.
? What are the speakers working on? | listening.main_idea |
* A catalog
- A website
- A video
- A store display
= Catalog sản phẩm.
? What is Ana doing? | listening.detail |
* Checking some text
- Taking photos
- Calling a printer
- Planning a trade show
= Kiểm tra mô tả sản phẩm.
? What does the man say he will do? | listening.next_action |
* Send a file to a printer
- Contact a client
- Book a booth
- Revise the photos
= Gửi đi in chậm nhất ngày mai.
~ catalog, trade show

@f17_p3_06 p=3 d=4 t=transportation u=TEST
> M AU: Excuse me, does this bus go to the National Museum?
> W US: It used to, but the route changed last month. Now you need to take the number twelve.
> M AU: Oh, I see. Where can I catch that one?
> W US: The stop is right across the street. But it only comes every thirty minutes.
> M AU: Then maybe I'll just walk.
? What does the man want to know? | listening.detail |
* Which bus goes to a museum
- How much a ticket costs
- When a museum opens
- Where to buy a map
= Xe buýt nào đến bảo tàng.
? What does the woman say about the bus route? | listening.detail |
* It recently changed.
- It is very crowded.
- It has been canceled.
- It is free on weekends.
= Tuyến đổi tháng trước.
? What does the woman imply when she says, "it only comes every thirty minutes"? | listening.implied_meaning | d=5
* The man may have to wait a long time.
- The bus is always on time.
- The man should take a taxi to the airport.
- The bus stop is far away.
= Ngụ ý phải chờ lâu.
~ route, catch

@f17_p3_07 p=3 d=3 t=events u=TEST
> W CA: Hello, I'm organizing a retirement party for a colleague, and I'm interested in renting your garden room.
> M UK: Of course. How many guests are you expecting?
> W CA: About forty. And we'd like to have music.
> M UK: That's fine, but music has to end by ten P.M. because of the neighbors.
? What event is the woman planning? | listening.main_idea |
* A retirement party
- A wedding
- A business conference
- A concert
= Tiệc nghỉ hưu.
? How many guests does the woman expect? | listening.detail |
* About forty
- About fourteen
- About one hundred
- About ten
= Khoảng 40.
? What rule does the man mention? | listening.detail |
* Music must end at a certain time.
- Food cannot be brought in.
- Guests must park on the street.
- Decorations are not allowed.
= Nhạc phải tắt trước 10 giờ.
~ retirement, colleague

@f17_p3_08 p=3 d=4 t=manufacturing u=TEST
> M US: Kara, the quality team found scratches on some of the phone cases we made yesterday.
> W AU: How many?
> M US: About three hundred. It looks like one of the machines needs to be adjusted.
> W AU: Let's stop that machine and check the rest of yesterday's order before we ship it.
? What problem does the man report? | listening.problem |
* Some products are damaged.
- A shipment is missing.
- A worker is absent.
- An order was canceled.
= Vỏ điện thoại bị trầy.
? What does the man think is the cause? | listening.reason |
* A machine is not set correctly.
- The materials are poor.
- The workers need training.
- The boxes are too small.
= Máy cần chỉnh.
? What does the woman want to do? | listening.suggestion |
* Inspect the remaining items
- Ship the order now
- Buy a new machine
- Contact the customer
= Kiểm tra phần còn lại trước khi giao.
~ scratch, adjust

@f17_p3_09 p=3 d=4 t=office u=TEST
> W UK: Daniel, are you joining us for the team dinner on Friday?
> M CA: I'd love to, but I'm still not finished with the quarterly report.
> W UK: The deadline isn't until next Wednesday.
> M CA: That's true. Then I'll come. Where is it?
> W UK: At the Thai restaurant near the station. We're meeting at seven.
? What event are the speakers discussing? | listening.main_idea |
* A team dinner
- A client meeting
- A training session
- A going-away party
= Bữa tối nhóm.
? Why does the woman say, "The deadline isn't until next Wednesday"? | listening.implied_meaning | d=5
* To suggest the man has enough time
- To complain about a schedule
- To ask for help with a report
- To change the date of the dinner
= Ngụ ý còn thời gian, nên đi.
? Where will the dinner take place? | listening.location |
* Near a train station
- At the office
- At a hotel
- In the woman's home
= Nhà hàng Thái gần ga.
~ quarterly, deadline

@f17_p3_10 p=3 d=4 t=technology u=TEST
> M US: Thanks for meeting with me, Zoe and Karim. Our customers say our mobile app is hard to use.
> W US: Most complaints are about the payment screen. It has too many steps.
> M AU: I could design a simpler version. Maybe with just two steps.
> M US: Great. Karim, please show us a draft at next week's meeting.
? What is the main topic of the conversation? | listening.main_idea |
* Improving a mobile app
- Hiring new designers
- Lowering prices
- Opening a store
= Cải thiện ứng dụng.
? What do most customers complain about? | listening.detail |
* The payment process
- Slow delivery
- Product quality
- Customer service
= Màn hình thanh toán nhiều bước.
? What is Karim asked to do? | listening.request |
* Present a draft design
- Call some customers
- Write a report
- Test a website
= Trình bày bản phác thảo.
~ draft, step

@f17_p3_11 p=3 d=4 t=travel u=TEST
g: Car Rental Rates (per day)
g| Car type | Seats | Price
g| Economy | 4 | $35
g| Compact | 5 | $42
g| SUV | 7 | $70
g| Van | 9 | $85
> W CA: Hi, I'd like to rent a car for three days. There will be six of us.
> M US: OK. All of our larger cars are available this weekend.
> W CA: We'd like the cheapest option that fits everyone.
> M US: Then this one is perfect. Can I see your driver's license, please?
? How long does the woman want to rent a car? | listening.detail |
* Three days
- One day
- A week
- Six days
= Ba ngày.
? Look at the graphic. How much will the woman pay per day? | listening.graphic | d=4
* $70
- $35
- $42
- $85
= Sáu người, rẻ nhất đủ chỗ → SUV 7 chỗ, 70 đô.
? What does the man ask for? | listening.request |
* A driver's license
- A credit card
- A passport
- A reservation number
= Bằng lái xe.
~ rental, license

@f17_p3_12 p=3 d=5 t=events u=TEST
g: Seminar Rooms
g| Room | Capacity | Projector
g| Maple | 20 | No
g| Cedar | 30 | Yes
g| Birch | 50 | Yes
g| Pine | 80 | Yes
> M UK: I'm booking a room for the sales seminar on May fifth. We have thirty-five people registered.
> W AU: Then you'll need one that holds more than thirty. Do you need a projector?
> M UK: Yes, definitely. And we'd like the smallest room that works, so it doesn't feel empty.
> W AU: All right. I'll reserve it for you now.
? What event is the man planning? | listening.main_idea |
* A sales seminar
- A job fair
- A press conference
- A product launch
= Hội thảo bán hàng.
? Look at the graphic. Which room will the woman reserve? | listening.graphic | d=4
* Birch
- Maple
- Cedar
- Pine
= 35 người, có máy chiếu, nhỏ nhất → Birch.
? Why does the man want a small room? | listening.reason |
* So it will not feel empty
- To save money
- Because it is quieter
- Because it is closer to the lobby
= Không muốn phòng trống trải.
~ capacity, register

@f17_p3_13 p=3 d=5 t=retail u=TEST
g: Hardware Store — Floor Guide
g| Aisle | Products
g| 1 | Paint
g| 2 | Garden Tools
g| 3 | Lighting
g| 4 | Plumbing
> W US: Excuse me, I'm looking for light bulbs for my kitchen.
> M CA: They're in the lighting aisle. But we've just moved the bulbs to the end of the garden tools aisle because of a special sale.
> W US: Oh, thanks. Are they all on sale?
> M CA: Only the energy-saving ones. They're twenty percent off this week.
? What is the woman looking for? | listening.detail |
* Light bulbs
- Paint
- Kitchen tools
- Pipes
= Bóng đèn.
? Look at the graphic. Where will the woman most likely go? | listening.graphic | d=4
* Aisle 2
- Aisle 1
- Aisle 3
- Aisle 4
= Bóng đèn chuyển sang cuối dãy dụng cụ làm vườn → dãy 2.
? What is on sale this week? | listening.detail |
* Energy-saving bulbs
- Garden tools
- Kitchen lights
- All lighting products
= Bóng tiết kiệm điện giảm 20%.
~ aisle, energy-saving

// Part 4 — 10 talks
@f17_p4_01 p=4 d=2 t=travel u=TEST
> M UK: Good afternoon, passengers. This is your captain speaking. We're now flying at thirty-five thousand feet, and we expect to land in Toronto about fifteen minutes early. The weather in Toronto is sunny and cool. In a few minutes, our flight attendants will begin serving drinks and a light snack. Please keep your seat belts fastened while seated.
? Who is the speaker? | listening.speaker |
* A pilot
- A flight attendant
- A travel agent
- A weather reporter
= Cơ trưởng.
? What does the speaker say about the flight? | listening.detail |
* It will arrive early.
- It will be delayed.
- It is fully booked.
- It will stop in another city.
= Hạ cánh sớm 15 phút.
? What will happen in a few minutes? | listening.next_action |
* Drinks will be served.
- The plane will land.
- A movie will begin.
- Passengers will fill out forms.
= Phục vụ đồ uống.
~ captain, fasten

@f17_p4_02 p=4 d=3 t=retail u=TEST
> W AU: Hi, Mr. Grant. This is Leah from Sunset Furniture. The sofa you ordered has arrived at our warehouse, and we'd like to arrange delivery. Our trucks deliver in your area on Tuesdays and Thursdays. I know you said you work long hours. We can also deliver on Saturday morning for a small extra fee. Please call me back at 555-0192.
? Why is the speaker calling? | listening.purpose |
* To arrange a delivery
- To confirm a payment
- To advertise a sale
- To apologize for a delay
= Sắp xếp giao hàng.
? Why does the speaker say, "I know you said you work long hours"? | listening.implied_meaning | d=5
* To explain why she is offering another option
- To complain about a missed call
- To recommend a different product
- To ask him to change jobs
= Giải thích lý do đề nghị giao thứ Bảy.
? What is mentioned about Saturday delivery? | listening.detail |
* It costs extra.
- It is free.
- It is not available.
- It is only in the afternoon.
= Phụ phí nhỏ.
~ warehouse, extra fee

@f17_p4_03 p=4 d=3 t=media u=TEST
> M US: Welcome back to Garden Talk. Today's guest is Rita Moreno, a landscape designer who has created gardens for hotels across the country. Rita will share tips on choosing plants that need very little water. That's a hot topic this summer, with the dry weather we've been having. If you'd like to ask Rita a question, send us a message on our website.
? What is Rita Moreno's profession? | listening.detail |
* Landscape designer
- Hotel manager
- Weather reporter
- Farmer
= Thiết kế cảnh quan.
? What will Rita Moreno talk about? | listening.main_idea |
* Plants that need little water
- Hotel decorations
- Indoor plants
- Growing vegetables
= Cây ít cần nước.
? How can listeners ask questions? | listening.detail |
* By sending a message online
- By calling the station
- By writing a letter
- By visiting the studio
= Gửi tin nhắn trên website.
~ landscape, tip

@f17_p4_04 p=4 d=3 t=office u=TEST
> W CA: Good morning, everyone. As you know, our company is moving to the new building on Grant Avenue next month. Before the move, please pack the items on your desk into the boxes that will be delivered on Monday. Label each box with your name and new desk number. The moving company will take care of all computers and furniture.
? What is the main topic of the talk? | listening.main_idea |
* An office move
- A new project
- A cleaning schedule
- A company party
= Chuyển văn phòng.
? What should listeners write on their boxes? | listening.detail |
* Their name and desk number
- The date of the move
- A list of contents
- Their department name
= Tên và số bàn mới.
? Who will move the computers? | listening.detail |
* A moving company
- The IT department
- The listeners
- The building manager
= Công ty chuyển nhà.
~ label, furniture

@f17_p4_05 p=4 d=4 t=hr u=TEST
> M AU: Hello, everyone, and welcome to your first day at Corbin Insurance. This morning, you'll meet your department managers and get your ID badges. After lunch, you'll set up your computers with help from our IT team. I know it's a lot of information for one day. Don't worry—you'll each have a mentor for your first month to answer your questions.
? Who most likely are the listeners? | listening.listener |
* New employees
- Insurance customers
- IT technicians
- Department managers
= Nhân viên mới.
? What will the listeners do after lunch? | listening.next_action |
* Set up their computers
- Meet their managers
- Receive ID badges
- Visit a client
= Cài đặt máy tính.
? Why does the speaker say, "I know it's a lot of information for one day"? | listening.implied_meaning | d=5
* To reassure the listeners
- To apologize for a long meeting
- To ask listeners to take notes
- To shorten the schedule
= Trấn an trước khi nói có người hướng dẫn.
~ mentor, badge

@f17_p4_06 p=4 d=3 t=events u=TEST
> W UK: Thank you for coming to the Riverside Food Festival. This year, we have more than sixty food stands from local restaurants. Please remember that all stands accept only tokens, which you can buy at the blue tents near the entrance. Cooking demonstrations will take place on the main stage every hour, starting at noon.
? How many food stands are at the festival? | listening.detail |
* More than sixty
- About sixteen
- About thirty
- More than one hundred
= Hơn 60 gian.
? What must visitors use to pay at the stands? | listening.detail |
* Tokens
- Credit cards
- Cash
- Mobile phones
= Chỉ nhận thẻ token.
? What will happen every hour? | listening.detail |
* Cooking demonstrations
- Prize drawings
- Live music
- Food contests
= Biểu diễn nấu ăn.
~ token, demonstration

@f17_p4_07 p=4 d=4 t=finance u=TEST
> M CA: Good afternoon. I'm Victor Hale from Granite Bank, and today I'll explain our new mobile banking features. Customers can now deposit checks simply by taking a photo with their phone. You can also set up alerts for large purchases. These features are free for all account holders. At the end of this session, I'll help you download the app.
? Who is the speaker? | listening.speaker |
* A bank representative
- A phone salesperson
- A software designer
- A photographer
= Đại diện ngân hàng.
? What new feature is mentioned? | listening.detail |
* Depositing checks with a phone
- Opening an account online
- Lower interest rates
- Longer branch hours
= Nộp séc bằng ảnh chụp.
? What will the speaker do at the end of the session? | listening.next_action |
* Help listeners download an app
- Answer questions by e-mail
- Open new accounts
- Give out gifts
= Giúp tải ứng dụng.
~ deposit, alert

@f17_p4_08 p=4 d=4 t=manufacturing u=TEST
> W US: Attention, all warehouse staff. The forklift in loading area C has a problem with its brakes, so please don't use it today. A technician will arrive tomorrow morning to repair it. In the meantime, there are two forklifts in area A. Well, we still have twelve trucks to load before five. Please work together and share the equipment.
? What problem does the speaker mention? | listening.problem |
* A vehicle needs repairs.
- A truck is late.
- Some staff are absent.
- A loading area is closed.
= Xe nâng hỏng phanh.
? When will a technician arrive? | listening.detail |
* Tomorrow morning
- This afternoon
- At five o'clock
- Next week
= Sáng mai.
? What does the speaker imply when she says, "we still have twelve trucks to load before five"? | listening.implied_meaning | d=5
* The staff must keep working efficiently.
- Some trucks will be sent away.
- The deadline has been extended.
- More forklifts have been ordered.
= Ngụ ý vẫn phải làm hiệu quả.
~ forklift, brake

@f17_p4_09 p=4 d=4 t=transportation u=TEST
g: Train Departures
g| Destination | Time | Platform
g| Boston | 9:10 | 2
g| New Haven | 9:25 | 4
g| Albany | 9:40 | 5
g| Hartford | 9:55 | 6
> M UK: Good morning, passengers. Because of track repairs, the train to Albany will depart from platform one instead of its usual platform. All other trains are running on time. We remind passengers that tickets must be purchased before boarding. Tickets bought on the train will include a five-dollar extra charge.
? Look at the graphic. Which platform is not being used by its scheduled train? | listening.graphic | d=4
* Platform 5
- Platform 2
- Platform 4
- Platform 6
= Tàu Albany chuyển sang sân ga 1 → sân ga 5 không dùng.
? Why has a change been made? | listening.reason |
* Track repairs are being made.
- A train is delayed.
- The weather is bad.
- A platform is crowded.
= Sửa đường ray.
? What happens if passengers buy tickets on the train? | listening.detail |
* They pay an additional fee.
- They receive a discount.
- They must stand.
- They get a paper ticket.
= Phụ thu 5 đô.
~ depart, boarding

@f17_p4_10 p=4 d=5 t=marketing u=TEST
g: Website Visitors by Source
g| Source | Visitors
g| Search engines | 42%
g| Social media | 28%
g| E-mail newsletter | 18%
g| Online ads | 12%
> W AU: Let's look at where our website visitors came from last month. Search engines are still our biggest source. But I want to focus on the source that brought in the fewest visitors. We spent a lot of money on it, so it should be performing better. I'd like the design team to create new versions and test them next month.
? What is the speaker discussing? | listening.main_idea |
* Sources of website traffic
- A new website design
- Social media accounts
- Sales results
= Nguồn truy cập web.
? Look at the graphic. Which source will the team work on? | listening.graphic | d=4
* Online ads
- Search engines
- Social media
- E-mail newsletter
= Ít nhất → quảng cáo trực tuyến 12%.
? What does the speaker ask the design team to do? | listening.request |
* Create and test new versions
- Reduce the budget
- Write a newsletter
- Hire more staff
= Tạo và thử phiên bản mới.
~ source, perform
