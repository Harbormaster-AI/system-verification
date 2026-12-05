
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class OnboardingTaskEndpoints
{
    public static IEndpointRouteBuilder MapOnboardingTaskEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/onboardingTask").WithTags("OnboardingTasks");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignEmployment", AssignEmployment);
        group.MapPut("/unassignEmployment", UnassignEmployment);
        group.MapPut("/assignAssigneeCandidate", AssignAssigneeCandidate);
        group.MapPut("/unassignAssigneeCandidate", UnassignAssigneeCandidate);
        group.MapPut("/assignAssigneeRecruiter", AssignAssigneeRecruiter);
        group.MapPut("/unassignAssigneeRecruiter", UnassignAssigneeRecruiter);
        group.MapPut("/assignRelatedOffer", AssignRelatedOffer);
        group.MapPut("/unassignRelatedOffer", UnassignRelatedOffer);


        return app;
    }

    private static async Task<IResult> Create(
        OnboardingTaskRequest request,
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToOnboardingTask(request);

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
        OnboardingTaskRequest request,
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToOnboardingTask(request);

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
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {

        var onboardingTask = await service.Get(identifier, cancellationToken);
        return onboardingTask is null ? Results.NotFound() : Results.Ok(onboardingTask);
    }


    private static async Task<IResult> GetAll(
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(OnboardingTaskResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignEmployment(
        AssociationRequest request,
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignEmployment(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignEmployment(
    AssociationRequest request,
    IOnboardingTaskService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignEmployment(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignAssigneeCandidate(
        AssociationRequest request,
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignAssigneeCandidate(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignAssigneeCandidate(
    AssociationRequest request,
    IOnboardingTaskService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignAssigneeCandidate(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignAssigneeRecruiter(
        AssociationRequest request,
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignAssigneeRecruiter(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignAssigneeRecruiter(
    AssociationRequest request,
    IOnboardingTaskService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignAssigneeRecruiter(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignRelatedOffer(
        AssociationRequest request,
        IOnboardingTaskService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignRelatedOffer(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignRelatedOffer(
    AssociationRequest request,
    IOnboardingTaskService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignRelatedOffer(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static OnboardingTask mapRequestToOnboardingTask(OnboardingTaskRequest request)
    {
        var model = new OnboardingTask
        {
            Id = request.Id,
            TaskName = request.TaskName,
            DueDate = request.DueDate,
            Completed = request.Completed,
        };
        return model;
    }

}
