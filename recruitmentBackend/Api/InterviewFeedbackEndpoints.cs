
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class InterviewFeedbackEndpoints
{
    public static IEndpointRouteBuilder MapInterviewFeedbackEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/interviewFeedback").WithTags("InterviewFeedbacks");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignInterview", AssignInterview);
        group.MapPut("/unassignInterview", UnassignInterview);
        group.MapPut("/assignInterviewer", AssignInterviewer);
        group.MapPut("/unassignInterviewer", UnassignInterviewer);


        return app;
    }

    private static async Task<IResult> Create(
        InterviewFeedbackRequest request,
        IInterviewFeedbackService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToInterviewFeedback(request);

        try
        {
            await service.Create(model, cancellationToken);
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }

        return Results.NoContent();
    }

    private static async Task<IResult> Update(
        InterviewFeedbackRequest request,
        IInterviewFeedbackService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToInterviewFeedback(request);

        try
        {
            var updated = await service.Update(model, cancellationToken);
            return updated ? Results.NoContent() : Results.NotFound();
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }
    }


    private static async Task<IResult> Get(
        IdentifierRequest identifier,
        IInterviewFeedbackService service,
        CancellationToken cancellationToken)
    {

        var interviewFeedback = await service.Get(identifier, cancellationToken);
        return interviewFeedback is null ? Results.NotFound() : Results.Ok(interviewFeedback);
    }


    private static async Task<IResult> GetAll(
        IInterviewFeedbackService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(InterviewFeedbackResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IInterviewFeedbackService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignInterview(
        AssociationRequest request,
        IInterviewFeedbackService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignInterview(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignInterview(
    AssociationRequest request,
    IInterviewFeedbackService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignInterview(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignInterviewer(
        AssociationRequest request,
        IInterviewFeedbackService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignInterviewer(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignInterviewer(
    AssociationRequest request,
    IInterviewFeedbackService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignInterviewer(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static InterviewFeedback mapRequestToInterviewFeedback(InterviewFeedbackRequest request)
    {
        var model = new InterviewFeedback
        {
            Id = request.Id,
            Rating = request.Rating,
            Comments = request.Comments,
            SubmittedAt = request.SubmittedAt,
            Recommendation = request.Recommendation,
        };
        return model;
    }

}
